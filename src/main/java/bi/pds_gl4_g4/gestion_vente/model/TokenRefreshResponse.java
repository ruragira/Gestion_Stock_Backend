package bi.pds_gl4_g4.gestion_vente.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class TokenRefreshResponse {
    private String accessToken;
    private String refreshToken;
    /** Toujours "Bearer". */
    private String tokenType;
}
