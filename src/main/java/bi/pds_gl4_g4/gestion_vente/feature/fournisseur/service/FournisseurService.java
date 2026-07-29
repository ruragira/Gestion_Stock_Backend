package bi.pds_gl4_g4.gestion_vente.feature.fournisseur.service;

import java.util.List;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import bi.pds_gl4_g4.gestion_vente.events.BeforeDeleteFournisseur;
import bi.pds_gl4_g4.gestion_vente.feature.fournisseur.dto.FournisseurDTO;
import bi.pds_gl4_g4.gestion_vente.feature.fournisseur.entity.Fournisseur;
import bi.pds_gl4_g4.gestion_vente.feature.fournisseur.repository.FournisseurRepository;
import bi.pds_gl4_g4.gestion_vente.util.NotFoundException;


@Service
public class FournisseurService {

    private final FournisseurRepository fournisseurRepository;
    private final ApplicationEventPublisher publisher;

    public FournisseurService(final FournisseurRepository fournisseurRepository,
            final ApplicationEventPublisher publisher) {
        this.fournisseurRepository = fournisseurRepository;
        this.publisher = publisher;
    }

    public List<FournisseurDTO> findAll() {
        final List<Fournisseur> fournisseurs = fournisseurRepository.findAll(Sort.by("id"));
        return fournisseurs.stream()
                .map(fournisseur -> mapToDTO(fournisseur, new FournisseurDTO()))
                .toList();
    }

    public FournisseurDTO get(final Integer id) {
        return fournisseurRepository.findById(id)
                .map(fournisseur -> mapToDTO(fournisseur, new FournisseurDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public FournisseurDTO create(final FournisseurDTO fournisseurDTO) {
        final Fournisseur fournisseur = new Fournisseur();
        mapToEntity(fournisseurDTO, fournisseur);
        final Fournisseur saved = fournisseurRepository.save(fournisseur);
        return mapToDTO(saved, new FournisseurDTO());
    }

    public FournisseurDTO update(final Integer id, final FournisseurDTO fournisseurDTO) {
        final Fournisseur fournisseur = fournisseurRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(fournisseurDTO, fournisseur);
        final Fournisseur saved = fournisseurRepository.save(fournisseur);
        return mapToDTO(saved, new FournisseurDTO());
    }

    public void delete(final Integer id) {
        final Fournisseur fournisseur = fournisseurRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        publisher.publishEvent(new BeforeDeleteFournisseur(id));
        fournisseurRepository.delete(fournisseur);
    }

    private FournisseurDTO mapToDTO(final Fournisseur fournisseur,
            final FournisseurDTO fournisseurDTO) {
        fournisseurDTO.setId(fournisseur.getId());
        fournisseurDTO.setNom(fournisseur.getNom());
        fournisseurDTO.setAdresse(fournisseur.getAdresse());
        fournisseurDTO.setTelephone(fournisseur.getTelephone());
        fournisseurDTO.setNif(fournisseur.getNif());
        fournisseurDTO.setRc(fournisseur.getRc());
        return fournisseurDTO;
    }

    private Fournisseur mapToEntity(final FournisseurDTO fournisseurDTO,
            final Fournisseur fournisseur) {
        fournisseur.setNom(fournisseurDTO.getNom());
        fournisseur.setAdresse(fournisseurDTO.getAdresse());
        fournisseur.setTelephone(fournisseurDTO.getTelephone());
        fournisseur.setNif(fournisseurDTO.getNif());
        fournisseur.setRc(fournisseurDTO.getRc());
        return fournisseur;
    }

}
