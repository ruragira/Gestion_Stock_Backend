package bi.pds_gl4_g4.gestion_vente.model;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class TokenRefreshRequest {

    @NotBlank(message = "Le refresh token est obligatoire")
    private String refreshToken;
}
