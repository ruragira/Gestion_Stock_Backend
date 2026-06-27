package bi.pds_gl4_g4.gestion_vente.repos;

import bi.pds_gl4_g4.gestion_vente.domain.Produit;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ProduitRepository extends JpaRepository<Produit, Integer> {

    Produit findFirstByCategorieId(Integer id);

    Produit findFirstByUtilisateurId(Integer id);

}
