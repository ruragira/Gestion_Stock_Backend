package bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.entity.Utilisateur;


public interface UtilisateurRepository extends JpaRepository<Utilisateur, Integer> {
    Optional<Utilisateur> findByUsername(String username);

    boolean existsByUsername(String username);

    //boolean existsByEmail(String email);
}
