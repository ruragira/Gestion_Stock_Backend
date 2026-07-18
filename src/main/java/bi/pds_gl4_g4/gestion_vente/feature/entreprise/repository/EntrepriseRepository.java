package bi.pds_gl4_g4.gestion_vente.feature.entreprise.repository;

import bi.pds_gl4_g4.gestion_vente.feature.entreprise.entity.Entreprise;
import org.springframework.data.jpa.repository.JpaRepository;


public interface EntrepriseRepository extends JpaRepository<Entreprise, Integer> {
}
