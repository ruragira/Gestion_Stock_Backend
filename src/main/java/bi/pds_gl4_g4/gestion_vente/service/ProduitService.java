package bi.pds_gl4_g4.gestion_vente.service;

import bi.pds_gl4_g4.gestion_vente.domain.Categorie;
import bi.pds_gl4_g4.gestion_vente.domain.Produit;
import bi.pds_gl4_g4.gestion_vente.domain.Utilisateur;
import bi.pds_gl4_g4.gestion_vente.events.BeforeDeleteCategorie;
import bi.pds_gl4_g4.gestion_vente.events.BeforeDeleteProduit;
import bi.pds_gl4_g4.gestion_vente.events.BeforeDeleteUtilisateur;
import bi.pds_gl4_g4.gestion_vente.model.ProduitDTO;
import bi.pds_gl4_g4.gestion_vente.repos.CategorieRepository;
import bi.pds_gl4_g4.gestion_vente.repos.ProduitRepository;
import bi.pds_gl4_g4.gestion_vente.repos.UtilisateurRepository;
import bi.pds_gl4_g4.gestion_vente.util.NotFoundException;
import bi.pds_gl4_g4.gestion_vente.util.ReferencedException;
import java.util.List;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
public class ProduitService {

    private final ProduitRepository produitRepository;
    private final CategorieRepository categorieRepository;
    private final UtilisateurRepository utilisateurRepository;
    private final ApplicationEventPublisher publisher;

    public ProduitService(final ProduitRepository produitRepository,
            final CategorieRepository categorieRepository,
            final UtilisateurRepository utilisateurRepository,
            final ApplicationEventPublisher publisher) {
        this.produitRepository = produitRepository;
        this.categorieRepository = categorieRepository;
        this.utilisateurRepository = utilisateurRepository;
        this.publisher = publisher;
    }

    public List<ProduitDTO> findAll() {
        final List<Produit> produits = produitRepository.findAll(Sort.by("id"));
        return produits.stream()
                .map(produit -> mapToDTO(produit, new ProduitDTO()))
                .toList();
    }

    public ProduitDTO get(final Integer id) {
        return produitRepository.findById(id)
                .map(produit -> mapToDTO(produit, new ProduitDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public Integer create(final ProduitDTO produitDTO) {
        final Produit produit = new Produit();
        mapToEntity(produitDTO, produit);
        return produitRepository.save(produit).getId();
    }

    public void update(final Integer id, final ProduitDTO produitDTO) {
        final Produit produit = produitRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(produitDTO, produit);
        produitRepository.save(produit);
    }

    public void delete(final Integer id) {
        final Produit produit = produitRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        publisher.publishEvent(new BeforeDeleteProduit(id));
        produitRepository.delete(produit);
    }

    private ProduitDTO mapToDTO(final Produit produit, final ProduitDTO produitDTO) {
        produitDTO.setId(produit.getId());
        produitDTO.setNom(produit.getNom());
        produitDTO.setDescription(produit.getDescription());
        produitDTO.setPrixUnitaire(produit.getPrixUnitaire());
        produitDTO.setQuantite(produit.getQuantite());
        produitDTO.setDelais(produit.getDelais());
        produitDTO.setCategorie(produit.getCategorie() == null ? null : produit.getCategorie().getId());
        produitDTO.setUtilisateur(produit.getUtilisateur() == null ? null : produit.getUtilisateur().getId());
        return produitDTO;
    }

    private Produit mapToEntity(final ProduitDTO produitDTO, final Produit produit) {
        produit.setNom(produitDTO.getNom());
        produit.setDescription(produitDTO.getDescription());
        produit.setPrixUnitaire(produitDTO.getPrixUnitaire());
        produit.setQuantite(produitDTO.getQuantite());
        produit.setDelais(produitDTO.getDelais());
        final Categorie categorie = produitDTO.getCategorie() == null ? null : categorieRepository.findById(produitDTO.getCategorie())
                .orElseThrow(() -> new NotFoundException("categorie not found"));
        produit.setCategorie(categorie);
        final Utilisateur utilisateur = produitDTO.getUtilisateur() == null ? null : utilisateurRepository.findById(produitDTO.getUtilisateur())
                .orElseThrow(() -> new NotFoundException("utilisateur not found"));
        produit.setUtilisateur(utilisateur);
        return produit;
    }

    @EventListener(BeforeDeleteCategorie.class)
    public void on(final BeforeDeleteCategorie event) {
        final ReferencedException referencedException = new ReferencedException();
        final Produit categorieProduit = produitRepository.findFirstByCategorieId(event.getId());
        if (categorieProduit != null) {
            referencedException.setKey("categorie.produit.categorie.referenced");
            referencedException.addParam(categorieProduit.getId());
            throw referencedException;
        }
    }

    @EventListener(BeforeDeleteUtilisateur.class)
    public void on(final BeforeDeleteUtilisateur event) {
        final ReferencedException referencedException = new ReferencedException();
        final Produit utilisateurProduit = produitRepository.findFirstByUtilisateurId(event.getId());
        if (utilisateurProduit != null) {
            referencedException.setKey("utilisateur.produit.utilisateur.referenced");
            referencedException.addParam(utilisateurProduit.getId());
            throw referencedException;
        }
    }

}
