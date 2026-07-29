package bi.pds_gl4_g4.gestion_vente.feature.paiment.service;

import bi.pds_gl4_g4.gestion_vente.feature.commande.dto.CommandeDTO;

import java.util.List;

import org.springframework.context.event.EventListener;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import bi.pds_gl4_g4.gestion_vente.events.BeforeDeleteCommande;
import bi.pds_gl4_g4.gestion_vente.feature.commande.entity.Commande;
import bi.pds_gl4_g4.gestion_vente.feature.commande.repository.CommandeRepository;
import bi.pds_gl4_g4.gestion_vente.feature.paiment.dto.PaiementDTO;
import bi.pds_gl4_g4.gestion_vente.feature.paiment.entity.Paiement;
import bi.pds_gl4_g4.gestion_vente.feature.paiment.repository.PaiementRepository;
import bi.pds_gl4_g4.gestion_vente.util.NotFoundException;
import bi.pds_gl4_g4.gestion_vente.util.ReferencedException;


@Service
public class PaiementService {

    private final PaiementRepository paiementRepository;
    private final CommandeRepository commandeRepository;

    public PaiementService(final PaiementRepository paiementRepository,
            final CommandeRepository commandeRepository) {
        this.paiementRepository = paiementRepository;
        this.commandeRepository = commandeRepository;
    }

    public List<PaiementDTO> findAll() {
        final List<Paiement> paiements = paiementRepository.findAll(Sort.by("id"));
        return paiements.stream()
                .map(paiement -> mapToDTO(paiement, new PaiementDTO()))
                .toList();
    }

    public PaiementDTO get(final Integer id) {
        return paiementRepository.findById(id)
                .map(paiement -> mapToDTO(paiement, new PaiementDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public PaiementDTO create(final PaiementDTO paiementDTO) {
        final Paiement paiement = new Paiement();
        mapToEntity(paiementDTO, paiement);
        final Paiement saved = paiementRepository.save(paiement);
        return mapToDTO(saved, new PaiementDTO());
    }

    public PaiementDTO update(final Integer id, final PaiementDTO paiementDTO) {
        final Paiement paiement = paiementRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(paiementDTO, paiement);
        final Paiement saved = paiementRepository.save(paiement);
        return mapToDTO(saved, new PaiementDTO());
    }

    public void delete(final Integer id) {
        final Paiement paiement = paiementRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        paiementRepository.delete(paiement);
    }

    private PaiementDTO mapToDTO(final Paiement paiement, final PaiementDTO paiementDTO) {
        paiementDTO.setId(paiement.getId());
        paiementDTO.setDatePaiement(paiement.getDatePaiement());
        paiementDTO.setMontant(paiement.getMontant());
        if (paiement.getCommande() != null) {
            CommandeDTO nestedDTO = new CommandeDTO();
            nestedDTO.setId(paiement.getCommande().getId());
            paiementDTO.setCommande(nestedDTO);
        } else {
            paiementDTO.setCommande(null);
        }
        return paiementDTO;
    }

    private Paiement mapToEntity(final PaiementDTO paiementDTO, final Paiement paiement) {
        paiement.setDatePaiement(paiementDTO.getDatePaiement());
        paiement.setMontant(paiementDTO.getMontant());
        final Commande commande = (paiementDTO.getCommande() == null || paiementDTO.getCommande().getId() == null) ? null : commandeRepository.findById(paiementDTO.getCommande().getId())
                .orElseThrow(() -> new NotFoundException("commande not found"));
        paiement.setCommande(commande);
        return paiement;
    }

    @EventListener(BeforeDeleteCommande.class)
    public void on(final BeforeDeleteCommande event) {
        final ReferencedException referencedException = new ReferencedException();
        final Paiement commandePaiement = paiementRepository.findFirstByCommandeId(event.getId());
        if (commandePaiement != null) {
            referencedException.setKey("commande.paiement.commande.referenced");
            referencedException.addParam(commandePaiement.getId());
            throw referencedException;
        }
    }

}
