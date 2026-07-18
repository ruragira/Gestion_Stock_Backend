package bi.pds_gl4_g4.gestion_vente.feature.groupe.repository;

import bi.pds_gl4_g4.gestion_vente.feature.groupe.entity.Groupe;
import org.springframework.data.jpa.repository.JpaRepository;


public interface GroupeRepository extends JpaRepository<Groupe, Integer> {
}
