package bi.pds_gl4_g4.gestion_vente.feature.achat.service;

import bi.pds_gl4_g4.gestion_vente.feature.produits.dto.ProduitDTO;
import bi.pds_gl4_g4.gestion_vente.feature.fournisseur.dto.FournisseurDTO;

import java.util.List;

import org.springframework.context.event.EventListener;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import bi.pds_gl4_g4.gestion_vente.events.BeforeDeleteFournisseur;
import bi.pds_gl4_g4.gestion_vente.events.BeforeDeleteProduit;
import bi.pds_gl4_g4.gestion_vente.feature.achat.dto.AchatDTO;
import bi.pds_gl4_g4.gestion_vente.feature.achat.entity.Achat;
import bi.pds_gl4_g4.gestion_vente.feature.achat.repository.AchatRepository;
import bi.pds_gl4_g4.gestion_vente.feature.fournisseur.entity.Fournisseur;
import bi.pds_gl4_g4.gestion_vente.feature.fournisseur.repository.FournisseurRepository;
import bi.pds_gl4_g4.gestion_vente.feature.produits.entity.Produit;
import bi.pds_gl4_g4.gestion_vente.feature.produits.repository.ProduitRepository;
import bi.pds_gl4_g4.gestion_vente.util.NotFoundException;
import bi.pds_gl4_g4.gestion_vente.util.ReferencedException;


@Service
public class AchatService {

    private final AchatRepository achatRepository;
    private final ProduitRepository produitRepository;
    private final FournisseurRepository fournisseurRepository;

    public AchatService(final AchatRepository achatRepository,
            final ProduitRepository produitRepository,
            final FournisseurRepository fournisseurRepository) {
        this.achatRepository = achatRepository;
        this.produitRepository = produitRepository;
        this.fournisseurRepository = fournisseurRepository;
    }

    public List<AchatDTO> findAll() {
        final List<Achat> achats = achatRepository.findAll(Sort.by("id"));
        return achats.stream()
                .map(achat -> mapToDTO(achat, new AchatDTO()))
                .toList();
    }

    public AchatDTO get(final Integer id) {
        return achatRepository.findById(id)
                .map(achat -> mapToDTO(achat, new AchatDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public AchatDTO create(final AchatDTO achatDTO) {
        final Achat achat = new Achat();
        mapToEntity(achatDTO, achat);
        final Achat saved = achatRepository.save(achat);
        return mapToDTO(saved, new AchatDTO());
    }

    public AchatDTO update(final Integer id, final AchatDTO achatDTO) {
        final Achat achat = achatRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(achatDTO, achat);
        final Achat saved = achatRepository.save(achat);
        return mapToDTO(saved, new AchatDTO());
    }

    public void delete(final Integer id) {
        final Achat achat = achatRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        achatRepository.delete(achat);
    }

    private AchatDTO mapToDTO(final Achat achat, final AchatDTO achatDTO) {
        achatDTO.setId(achat.getId());
        achatDTO.setDateAchat(achat.getDateAchat());
        achatDTO.setQuantite(achat.getQuantite());
        achatDTO.setPrixTotal(achat.getPrixTotal());
        if (achat.getProduit() != null) {
            ProduitDTO nestedDTO = new ProduitDTO();
            nestedDTO.setId(achat.getProduit().getId());
            achatDTO.setProduit(nestedDTO);
        } else {
            achatDTO.setProduit(null);
        }
        if (achat.getFournisseur() != null) {
            FournisseurDTO nestedDTO = new FournisseurDTO();
            nestedDTO.setId(achat.getFournisseur().getId());
            achatDTO.setFournisseur(nestedDTO);
        } else {
            achatDTO.setFournisseur(null);
        }
        return achatDTO;
    }

    private Achat mapToEntity(final AchatDTO achatDTO, final Achat achat) {
        achat.setDateAchat(achatDTO.getDateAchat());
        achat.setQuantite(achatDTO.getQuantite());
        achat.setPrixTotal(achatDTO.getPrixTotal());
        final Produit produit = (achatDTO.getProduit() == null || achatDTO.getProduit().getId() == null) ? null : produitRepository.findById(achatDTO.getProduit().getId())
                .orElseThrow(() -> new NotFoundException("produit not found"));
        achat.setProduit(produit);
        final Fournisseur fournisseur = (achatDTO.getFournisseur() == null || achatDTO.getFournisseur().getId() == null) ? null : fournisseurRepository.findById(achatDTO.getFournisseur().getId())
                .orElseThrow(() -> new NotFoundException("fournisseur not found"));
        achat.setFournisseur(fournisseur);
        return achat;
    }

    @EventListener(BeforeDeleteProduit.class)
    public void on(final BeforeDeleteProduit event) {
        final ReferencedException referencedException = new ReferencedException();
        final Achat produitAchat = achatRepository.findFirstByProduitId(event.getId());
        if (produitAchat != null) {
            referencedException.setKey("produit.achat.produit.referenced");
            referencedException.addParam(produitAchat.getId());
            throw referencedException;
        }
    }

    @EventListener(BeforeDeleteFournisseur.class)
    public void on(final BeforeDeleteFournisseur event) {
        final ReferencedException referencedException = new ReferencedException();
        final Achat fournisseurAchat = achatRepository.findFirstByFournisseurId(event.getId());
        if (fournisseurAchat != null) {
            referencedException.setKey("fournisseur.achat.fournisseur.referenced");
            referencedException.addParam(fournisseurAchat.getId());
            throw referencedException;
        }
    }

}
