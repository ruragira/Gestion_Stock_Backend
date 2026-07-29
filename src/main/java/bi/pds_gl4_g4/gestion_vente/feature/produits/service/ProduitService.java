package bi.pds_gl4_g4.gestion_vente.feature.produits.service;

import bi.pds_gl4_g4.gestion_vente.feature.categorie.dto.CategorieDTO;
<<<<<<< HEAD
import bi.pds_gl4_g4.gestion_vente.feature.categorie.entity.Categorie;
import bi.pds_gl4_g4.gestion_vente.feature.produits.entity.Produit;
import bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.dto.UtilisateurDTO;
import bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.entity.Utilisateur;
import bi.pds_gl4_g4.gestion_vente.events.BeforeDeleteCategorie;
import bi.pds_gl4_g4.gestion_vente.events.BeforeDeleteProduit;
import bi.pds_gl4_g4.gestion_vente.events.BeforeDeleteUtilisateur;
import bi.pds_gl4_g4.gestion_vente.feature.produits.dto.ProduitDTO;
import bi.pds_gl4_g4.gestion_vente.feature.produits.dto.ProduitResponse;
import bi.pds_gl4_g4.gestion_vente.feature.categorie.repository.CategorieRepository;
import bi.pds_gl4_g4.gestion_vente.feature.produits.repository.ProduitRepository;
import bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.repository.UtilisateurRepository;
import bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.service.UtilisateurService;
import bi.pds_gl4_g4.gestion_vente.util.NotFoundException;
import bi.pds_gl4_g4.gestion_vente.util.ReferencedException;
=======
import bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.dto.UtilisateurDTO;

>>>>>>> main
import java.util.List;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import bi.pds_gl4_g4.gestion_vente.events.BeforeDeleteCategorie;
import bi.pds_gl4_g4.gestion_vente.events.BeforeDeleteProduit;
import bi.pds_gl4_g4.gestion_vente.events.BeforeDeleteUtilisateur;
import bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.entity.Utilisateur;
import bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.repository.UtilisateurRepository;
import bi.pds_gl4_g4.gestion_vente.feature.categorie.dto.CategorieDTO;
import bi.pds_gl4_g4.gestion_vente.feature.categorie.entity.Categorie;
import bi.pds_gl4_g4.gestion_vente.feature.categorie.repository.CategorieRepository;
import bi.pds_gl4_g4.gestion_vente.feature.produits.dto.OutProduitDTO;
import bi.pds_gl4_g4.gestion_vente.feature.produits.dto.ProduitDTO;
import bi.pds_gl4_g4.gestion_vente.feature.produits.entity.Produit;
import bi.pds_gl4_g4.gestion_vente.feature.produits.repository.ProduitRepository;
import bi.pds_gl4_g4.gestion_vente.util.NotFoundException;
import bi.pds_gl4_g4.gestion_vente.util.ReferencedException;


@Service
public class ProduitService {

    private final ProduitRepository produitRepository;
    private final CategorieRepository categorieRepository;
    private final UtilisateurRepository utilisateurRepository;
    private final ApplicationEventPublisher publisher;
    private final UtilisateurService service;


    public ProduitService(final ProduitRepository produitRepository,
            final CategorieRepository categorieRepository,
            final UtilisateurRepository utilisateurRepository,
            final ApplicationEventPublisher publisher,final UtilisateurService service) {
        this.produitRepository = produitRepository;
        this.categorieRepository = categorieRepository;
        this.utilisateurRepository = utilisateurRepository;
        this.publisher = publisher;
        this.service=service;
    }

    public List<ProduitResponse> findAll() {
        final List<Produit> produits = produitRepository.findAll(Sort.by("id"));
<<<<<<< HEAD
        return produits.stream()
                .map(produit -> mapToDTORes(produit, new ProduitResponse()))
                .toList();
=======
        return produits.stream().map(produit -> mapToDTO(produit, new ProduitDTO())).toList();
>>>>>>> main
    }

    public ProduitDTO get(final Integer id) {
        return produitRepository.findById(id)
                .map(produit -> mapToDTO(produit, new ProduitDTO()))
                .orElseThrow(NotFoundException::new);
    }

<<<<<<< HEAD
    public ProduitResponse create(final ProduitDTO produitDTO) {
        final Produit produit = new Produit();
        mapToEntity(produitDTO, produit);
        produit.setUtilisateur(service.recupererutilisateur());
        return mapToDTOCreated(produitRepository.save(produit));
=======
    public ProduitDTO create(final ProduitDTO produitDTO) {
        final Produit produit = new Produit();
        mapToEntity(produitDTO, produit);
        String username = org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication().getName();
        Utilisateur currentUtilisateur = utilisateurRepository.findByUsername(username).orElseThrow(NotFoundException::new);
        produit.setUtilisateur(currentUtilisateur);
        final Produit saved = produitRepository.save(produit);
        return mapToDTO(saved, new ProduitDTO());
>>>>>>> main
    }

    public ProduitDTO update(final Integer id, final ProduitDTO produitDTO) {
        final Produit produit = produitRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(produitDTO, produit);
        final Produit saved = produitRepository.save(produit);
        return mapToDTO(saved, new ProduitDTO());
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
<<<<<<< HEAD
        produitDTO.setCategorie(produit.getCategorie() == null ? null : produit.getCategorie().getId());
        produitDTO.setUtilisateur(produit.getUtilisateur() == null ? null : new UtilisateurDTO(produit.getUtilisateur().getNom()));

        produitDTO.setCategorieDTO(produit.getCategorie() == null ? null :  new CategorieDTO(produit.getCategorie().getNom(), produit.getCategorie().getDescription()));


=======
        if (produit.getCategorie() != null) {
            CategorieDTO nestedDTO = new CategorieDTO();
            nestedDTO.setId(produit.getCategorie().getId());
            produitDTO.setCategorie(nestedDTO);
        } else {
            produitDTO.setCategorie(null);
        }
        if (produit.getUtilisateur() != null) {
            UtilisateurDTO nestedDTO = new UtilisateurDTO();
            nestedDTO.setId(produit.getUtilisateur().getId());
            produitDTO.setUtilisateur(nestedDTO);
        } else {
            produitDTO.setUtilisateur(null);
        }
>>>>>>> main
        return produitDTO;
    }

     private ProduitResponse mapToDTOCreated(final Produit produit) {
       ProduitResponse produitDTO=new ProduitResponse();
        produitDTO.setId(produit.getId());
        produitDTO.setNom(produit.getNom());
        produitDTO.setDescription(produit.getDescription());
        produitDTO.setPrixUnitaire(produit.getPrixUnitaire());
        produitDTO.setDelais(produit.getDelais());
        produitDTO.setUtilisateur(produit.getUtilisateur() == null ? null : new UtilisateurDTO(produit.getUtilisateur().getNom()));
        produitDTO.setCategorie(produit.getCategorie() == null ? null :  new CategorieDTO(produit.getCategorie().getNom(), produit.getCategorie().getDescription()));


        return produitDTO;
    }


     private ProduitResponse mapToDTORes(final Produit produit, final ProduitResponse produitDTO) {

        produitDTO.setId(produit.getId());
        produitDTO.setNom(produit.getNom());
        produitDTO.setDescription(produit.getDescription());
        produitDTO.setPrixUnitaire(produit.getPrixUnitaire());
        produitDTO.setDelais(produit.getDelais());
        produitDTO.setUtilisateur(produit.getUtilisateur() == null ? null : new UtilisateurDTO(produit.getUtilisateur().getNom()));

        produitDTO.setCategorie(produit.getCategorie() == null ? null :  new CategorieDTO(produit.getCategorie().getNom(), produit.getCategorie().getDescription()));


        return produitDTO;
    }

    private Produit mapToEntity(final ProduitDTO produitDTO, final Produit produit) {
        produit.setNom(produitDTO.getNom());
        produit.setDescription(produitDTO.getDescription());
        produit.setPrixUnitaire(produitDTO.getPrixUnitaire());
        produit.setQuantite(produitDTO.getQuantite());
        produit.setIcon(produitDTO.getIcon());
        produit.setDelais(produitDTO.getDelais());
        final Categorie categorie = (produitDTO.getCategorie() == null || produitDTO.getCategorie().getId() == null) ? null : categorieRepository.findById(produitDTO.getCategorie().getId())
                .orElseThrow(() -> new NotFoundException("categorie not found"));
        produit.setCategorie(categorie);
<<<<<<< HEAD
        final Utilisateur utilisateur = produitDTO.getUtilisateur() == null ? null : utilisateurRepository.findById(produitDTO.getUtilisateur().getId())
                .orElseThrow(() -> new NotFoundException("utilisateur not found"));
        produit.setUtilisateur(utilisateur);
=======
>>>>>>> main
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
