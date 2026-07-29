package bi.pds_gl4_g4.gestion_vente.model;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.util.Set;

@Data
@Builder
@AllArgsConstructor
public class AuthResponse {
    /** Access token JWT (courte durée). */
    private String token;
    /** Refresh token opaque (longue durée). */
    private String refreshToken;
    private String tokenType;
    private Long userId;
    private String username;
    private Set<String> roles;
}
