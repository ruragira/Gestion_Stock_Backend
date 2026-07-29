package bi.pds_gl4_g4.gestion_vente.feature.entreprise.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import bi.pds_gl4_g4.gestion_vente.feature.entreprise.entity.Entreprise;


public interface EntrepriseRepository extends JpaRepository<Entreprise, Integer> {
}
