package bi.pds_gl4_g4.gestion_vente.feature.vente.service;

import bi.pds_gl4_g4.gestion_vente.feature.produits.dto.ProduitDTO;
import bi.pds_gl4_g4.gestion_vente.feature.commande.dto.CommandeDTO;

import java.util.List;

import org.springframework.context.event.EventListener;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import bi.pds_gl4_g4.gestion_vente.events.BeforeDeleteCommande;
import bi.pds_gl4_g4.gestion_vente.events.BeforeDeleteProduit;
import bi.pds_gl4_g4.gestion_vente.feature.commande.entity.Commande;
import bi.pds_gl4_g4.gestion_vente.feature.commande.repository.CommandeRepository;
import bi.pds_gl4_g4.gestion_vente.feature.produits.entity.Produit;
import bi.pds_gl4_g4.gestion_vente.feature.produits.repository.ProduitRepository;
import bi.pds_gl4_g4.gestion_vente.feature.vente.dto.VenteDTO;
import bi.pds_gl4_g4.gestion_vente.feature.vente.entity.Vente;
import bi.pds_gl4_g4.gestion_vente.feature.vente.repository.VenteRepository;
import bi.pds_gl4_g4.gestion_vente.util.NotFoundException;
import bi.pds_gl4_g4.gestion_vente.util.ReferencedException;


@Service
public class VenteService {

    private final VenteRepository venteRepository;
    private final ProduitRepository produitRepository;
    private final CommandeRepository commandeRepository;

    public VenteService(final VenteRepository venteRepository,
            final ProduitRepository produitRepository,
            final CommandeRepository commandeRepository) {
        this.venteRepository = venteRepository;
        this.produitRepository = produitRepository;
        this.commandeRepository = commandeRepository;
    }

    public List<VenteDTO> findAll() {
        final List<Vente> ventes = venteRepository.findAll(Sort.by("id"));
        return ventes.stream()
                .map(vente -> mapToDTO(vente, new VenteDTO()))
                .toList();
    }

    public VenteDTO get(final Integer id) {
        return venteRepository.findById(id)
                .map(vente -> mapToDTO(vente, new VenteDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public VenteDTO create(final VenteDTO venteDTO) {
        final Vente vente = new Vente();
        mapToEntity(venteDTO, vente);
        final Vente saved = venteRepository.save(vente);
        return mapToDTO(saved, new VenteDTO());
    }

    public VenteDTO update(final Integer id, final VenteDTO venteDTO) {
        final Vente vente = venteRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(venteDTO, vente);
        final Vente saved = venteRepository.save(vente);
        return mapToDTO(saved, new VenteDTO());
    }

    public void delete(final Integer id) {
        final Vente vente = venteRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        venteRepository.delete(vente);
    }

    private VenteDTO mapToDTO(final Vente vente, final VenteDTO venteDTO) {
        venteDTO.setId(vente.getId());
        venteDTO.setQuantite(vente.getQuantite());
        venteDTO.setTotal(vente.getTotal());
        if (vente.getProduit() != null) {
            ProduitDTO nestedDTO = new ProduitDTO();
            nestedDTO.setId(vente.getProduit().getId());
            venteDTO.setProduit(nestedDTO);
        } else {
            venteDTO.setProduit(null);
        }
        if (vente.getCommande() != null) {
            CommandeDTO nestedDTO = new CommandeDTO();
            nestedDTO.setId(vente.getCommande().getId());
            venteDTO.setCommande(nestedDTO);
        } else {
            venteDTO.setCommande(null);
        }
        return venteDTO;
    }

    private Vente mapToEntity(final VenteDTO venteDTO, final Vente vente) {
        vente.setQuantite(venteDTO.getQuantite());
        vente.setTotal(venteDTO.getTotal());
        final Produit produit = (venteDTO.getProduit() == null || venteDTO.getProduit().getId() == null) ? null : produitRepository.findById(venteDTO.getProduit().getId())
                .orElseThrow(() -> new NotFoundException("produit not found"));
        vente.setProduit(produit);
        final Commande commande = (venteDTO.getCommande() == null || venteDTO.getCommande().getId() == null) ? null : commandeRepository.findById(venteDTO.getCommande().getId())
                .orElseThrow(() -> new NotFoundException("commande not found"));
        vente.setCommande(commande);
        return vente;
    }

    @EventListener(BeforeDeleteProduit.class)
    public void on(final BeforeDeleteProduit event) {
        final ReferencedException referencedException = new ReferencedException();
        final Vente produitVente = venteRepository.findFirstByProduitId(event.getId());
        if (produitVente != null) {
            referencedException.setKey("produit.vente.produit.referenced");
            referencedException.addParam(produitVente.getId());
            throw referencedException;
        }
    }

    @EventListener(BeforeDeleteCommande.class)
    public void on(final BeforeDeleteCommande event) {
        final ReferencedException referencedException = new ReferencedException();
        final Vente commandeVente = venteRepository.findFirstByCommandeId(event.getId());
        if (commandeVente != null) {
            referencedException.setKey("commande.vente.commande.referenced");
            referencedException.addParam(commandeVente.getId());
            throw referencedException;
        }
    }

}
