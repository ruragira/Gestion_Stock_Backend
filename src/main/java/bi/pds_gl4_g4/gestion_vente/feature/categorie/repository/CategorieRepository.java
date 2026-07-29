package bi.pds_gl4_g4.gestion_vente.feature.categorie.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import bi.pds_gl4_g4.gestion_vente.feature.categorie.entity.Categorie;


public interface CategorieRepository extends JpaRepository<Categorie, Integer> {
}
