package bi.pds_gl4_g4.gestion_vente.feature.utilisateurgroupe.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import bi.pds_gl4_g4.gestion_vente.feature.utilisateurgroupe.entity.UtilisateurGroupes;


public interface UtilisateurGroupesRepository extends JpaRepository<UtilisateurGroupes, Integer> {

    UtilisateurGroupes findFirstByUtilisateurId(Integer id);

    UtilisateurGroupes findFirstByGroupeId(Integer id);

}
