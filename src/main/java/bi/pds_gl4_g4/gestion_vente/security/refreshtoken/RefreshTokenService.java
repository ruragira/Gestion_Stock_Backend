package bi.pds_gl4_g4.gestion_vente.security.refreshtoken;

import bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.entity.Utilisateur;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RefreshTokenService {

    @Value("${app.jwt.refresh-expiration-ms}")
    private long refreshExpirationMs;

    private final RefreshTokenRepository refreshTokenRepository;

    /**
     * Crée (ou renouvelle) un refresh token pour l'utilisateur.
     * On supprime d'abord les anciens pour assurer la rotation stricte.
     */
    @Transactional
    public RefreshToken createRefreshToken(Utilisateur utilisateur) {
        // Rotation : on invalide les anciens tokens de cet utilisateur
        refreshTokenRepository.deleteByUtilisateur(utilisateur);

        RefreshToken refreshToken = RefreshToken.builder()
                .utilisateur(utilisateur)
                .token(UUID.randomUUID().toString())
                .expiryDate(Instant.now().plusMillis(refreshExpirationMs))
                .build();

        return refreshTokenRepository.save(refreshToken);
    }

    /**
     * Retrouve un refresh token par sa valeur.
     * Lance {@link TokenRefreshException} s'il n'existe pas.
     */
    public RefreshToken findByToken(String token) {
        return refreshTokenRepository.findByToken(token)
                .orElseThrow(() -> new TokenRefreshException(token, "Token introuvable. Veuillez vous reconnecter."));
    }

    /**
     * Vérifie que le refresh token n'est pas expiré.
     * S'il est expiré, il est supprimé de la base et une exception est lancée.
     */
    @Transactional
    public RefreshToken verifyExpiration(RefreshToken token) {
        if (token.getExpiryDate().isBefore(Instant.now())) {
            refreshTokenRepository.delete(token);
            throw new TokenRefreshException(
                    token.getToken(),
                    "Token expiré. Veuillez vous reconnecter."
            );
        }
        return token;
    }

    /**
     * Supprime tous les refresh tokens d'un utilisateur (logout).
     */
    @Transactional
    public int deleteByUtilisateur(Utilisateur utilisateur) {
        return refreshTokenRepository.deleteByUtilisateur(utilisateur);
    }
}
