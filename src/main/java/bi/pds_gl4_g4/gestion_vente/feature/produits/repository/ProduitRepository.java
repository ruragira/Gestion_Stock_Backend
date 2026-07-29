package bi.pds_gl4_g4.gestion_vente.feature.produits.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import bi.pds_gl4_g4.gestion_vente.feature.produits.entity.Produit;


public interface ProduitRepository extends JpaRepository<Produit, Integer> {

    Produit findFirstByCategorieId(Integer id);

    Produit findFirstByUtilisateurId(Integer id);

}
