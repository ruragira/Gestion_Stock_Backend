package bi.pds_gl4_g4.gestion_vente.rest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bi.pds_gl4_g4.gestion_vente.model.AuthResponse;
import bi.pds_gl4_g4.gestion_vente.model.LoginRequest;
import bi.pds_gl4_g4.gestion_vente.model.RegisterRequest;
import bi.pds_gl4_g4.gestion_vente.model.TokenRefreshRequest;
import bi.pds_gl4_g4.gestion_vente.model.TokenRefreshResponse;
import bi.pds_gl4_g4.gestion_vente.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Tag(name = "Authentification", description = "Register, Login, Refresh token, Logout")
public class AuthController {

    private final AuthService authService;

    /**
     * POST /api/auth/register
     * Crée un nouveau compte utilisateur et retourne un access + refresh token.
     */
    @Operation(summary = "Créer un compte", description = "Inscription d'un nouvel utilisateur")
    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        AuthResponse response = authService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * POST /api/auth/login
     * Authentifie l'utilisateur et retourne un access + refresh token.
     */
    @Operation(summary = "Connexion", description = "Authentification par username / mot de passe")
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        AuthResponse response = authService.login(request);
        return ResponseEntity.ok(response);
    }

    /**
     * POST /api/auth/refresh
     * Renouvelle l'access token à partir d'un refresh token valide.
     * Applique la rotation : un nouveau refresh token est également retourné.
     *
     * Réponses possibles :
     *  200 OK            – nouveaux tokens
     *  401 UNAUTHORIZED  – refresh token expiré ou introuvable → l'utilisateur doit se reconnecter
     */
    @Operation(
            summary = "Renouveler le token",
            description = "Échange un refresh token contre un nouvel access token (+ rotation du refresh token)"
    )
    @PostMapping("/refresh")
    public ResponseEntity<TokenRefreshResponse> refresh(@Valid @RequestBody TokenRefreshRequest request) {
        TokenRefreshResponse response = authService.refresh(request);
        return ResponseEntity.ok(response);
    }

    /**
     * POST /api/auth/logout
     * Invalide tous les refresh tokens de l'utilisateur connecté.
     * L'access token reste techniquement valide jusqu'à son expiration (15 min),
     * mais aucun renouvellement ne sera possible.
     */
    @Operation(summary = "Déconnexion", description = "Invalide le refresh token côté serveur")
    @PostMapping("/logout")
    public ResponseEntity<Map<String, String>> logout(@AuthenticationPrincipal UserDetails userDetails) {
        authService.logout(userDetails.getUsername());
        return ResponseEntity.ok(Map.of("message", "Déconnexion réussie."));
    }
}
