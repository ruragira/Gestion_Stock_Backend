package bi.pds_gl4_g4.gestion_vente.security.refreshtoken;

import bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.entity.Utilisateur;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Entity
@Table(name = "refresh_tokens")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RefreshToken {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** La valeur opaque (UUID) envoyée au client. */
    @Column(nullable = false, unique = true, length = 512)
    private String token;

    /** Date d'expiration du refresh token. */
    @Column(nullable = false)
    private Instant expiryDate;

    /** Lien vers l'utilisateur propriétaire. */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "utilisateur_id", nullable = false)
    private Utilisateur utilisateur;
}
