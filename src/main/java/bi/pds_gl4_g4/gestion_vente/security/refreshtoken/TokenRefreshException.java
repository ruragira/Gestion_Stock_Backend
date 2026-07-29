package bi.pds_gl4_g4.gestion_vente.security.refreshtoken;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/** Lancée quand un refresh token est expiré ou introuvable. */
@ResponseStatus(HttpStatus.UNAUTHORIZED)
public class TokenRefreshException extends RuntimeException {

    public TokenRefreshException(String token, String message) {
        super(String.format("Refresh token [%s] : %s", token, message));
    }
}
