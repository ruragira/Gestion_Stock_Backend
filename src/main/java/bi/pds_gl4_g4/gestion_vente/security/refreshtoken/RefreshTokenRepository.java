package bi.pds_gl4_g4.gestion_vente.security.refreshtoken;

import bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.entity.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {

    Optional<RefreshToken> findByToken(String token);

    /** Supprime tous les refresh tokens d'un utilisateur (logout / rotation). */
    @Modifying
    @Query("DELETE FROM RefreshToken rt WHERE rt.utilisateur = :utilisateur")
    int deleteByUtilisateur(Utilisateur utilisateur);
}
