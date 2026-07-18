package bi.pds_gl4_g4.gestion_vente.feature.categorie.repository;

import bi.pds_gl4_g4.gestion_vente.feature.categorie.entity.Categorie;
import org.springframework.data.jpa.repository.JpaRepository;


public interface CategorieRepository extends JpaRepository<Categorie, Integer> {
}
