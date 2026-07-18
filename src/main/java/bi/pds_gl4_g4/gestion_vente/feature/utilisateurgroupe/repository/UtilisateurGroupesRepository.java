package bi.pds_gl4_g4.gestion_vente.feature.utilisateurgroupe.repository;

import bi.pds_gl4_g4.gestion_vente.feature.utilisateurgroupe.entity.UtilisateurGroupes;
import org.springframework.data.jpa.repository.JpaRepository;


public interface UtilisateurGroupesRepository extends JpaRepository<UtilisateurGroupes, Integer> {

    UtilisateurGroupes findFirstByUtilisateurId(Integer id);

    UtilisateurGroupes findFirstByGroupeId(Integer id);

}
