package bi.pds_gl4_g4.gestion_vente.service;

import bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.entity.Utilisateur;
import bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.repository.UtilisateurRepository;
import bi.pds_gl4_g4.gestion_vente.exception.BadRequestException;
import bi.pds_gl4_g4.gestion_vente.model.AuthResponse;
import bi.pds_gl4_g4.gestion_vente.model.LoginRequest;
import bi.pds_gl4_g4.gestion_vente.model.RegisterRequest;
import bi.pds_gl4_g4.gestion_vente.model.TokenRefreshRequest;
import bi.pds_gl4_g4.gestion_vente.model.TokenRefreshResponse;
import bi.pds_gl4_g4.gestion_vente.security.CustomUserDetailsService;
import bi.pds_gl4_g4.gestion_vente.security.JwtUtil;
import bi.pds_gl4_g4.gestion_vente.security.refreshtoken.RefreshToken;
import bi.pds_gl4_g4.gestion_vente.security.refreshtoken.RefreshTokenService;

import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UtilisateurRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final CustomUserDetailsService userDetailsService;
    private final JwtUtil jwtUtil;
    private final RefreshTokenService refreshTokenService;

    // ---------------------------------------------------------------- register
    @Transactional
    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new BadRequestException("Ce nom d'utilisateur est déjà pris.");
        }

        Utilisateur user = Utilisateur.builder()
                .nom(request.getNom())
                .prenom(request.getPrenom())
                .username(request.getUsername())
                .telephone(request.getTelephone())
                .motDePasse(passwordEncoder.encode(request.getPassword()))
                .build();

        userRepository.save(user);
        return buildAuthResponse(user);
    }

    // ----------------------------------------------------------------- login
    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        Utilisateur user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new BadRequestException("Identifiants invalides."));

        return buildAuthResponse(user);
    }

    // --------------------------------------------------------------- refresh
    /**
     * Renouvelle l'access token à partir d'un refresh token valide.
     * Applique la rotation : un nouveau refresh token est émis et l'ancien est supprimé.
     */
    @Transactional
    public TokenRefreshResponse refresh(TokenRefreshRequest request) {
        RefreshToken refreshToken = refreshTokenService.findByToken(request.getRefreshToken());
        refreshTokenService.verifyExpiration(refreshToken);

        Utilisateur user = refreshToken.getUtilisateur();

        // Rotation : nouveau refresh token, ancien supprimé
        RefreshToken newRefreshToken = refreshTokenService.createRefreshToken(user);

        UserDetails userDetails = userDetailsService.loadUserByUsername(user.getUsername());
        String newAccessToken = jwtUtil.generateToken(userDetails);

        return TokenRefreshResponse.builder()
                .accessToken(newAccessToken)
                .refreshToken(newRefreshToken.getToken())
                .tokenType("Bearer")
                .build();
    }

    // --------------------------------------------------------------- logout
    /**
     * Invalide tous les refresh tokens de l'utilisateur (déconnexion).
     */
    @Transactional
    public void logout(String username) {
        userRepository.findByUsername(username)
                .ifPresent(refreshTokenService::deleteByUtilisateur);
    }

    // ------------------------------------------------------------ helpers
    private AuthResponse buildAuthResponse(Utilisateur user) {
        UserDetails userDetails = userDetailsService.loadUserByUsername(user.getUsername());
        String accessToken = jwtUtil.generateToken(userDetails);
        RefreshToken refreshToken = refreshTokenService.createRefreshToken(user);

        Set<String> roles = new HashSet<>();

        // Rôles via groupes
        if (user.getUtilisateurUtilisateurGroupeses() != null) {
            user.getUtilisateurUtilisateurGroupeses().stream()
                    .filter(ug -> ug.getGroupe() != null)
                    .map(ug -> ug.getGroupe().getNom())
                    .forEach(roles::add);
        }

        // Permissions directes
        if (user.getUtilisateurUtilisateurPermissionses() != null) {
            user.getUtilisateurUtilisateurPermissionses().stream()
                    .filter(up -> up.getPermission() != null)
                    .map(up -> up.getPermission().getNom())
                    .forEach(roles::add);
        }

        return AuthResponse.builder()
                .token(accessToken)
                .refreshToken(refreshToken.getToken())
                .tokenType("Bearer")
                .userId(Long.valueOf(user.getId()))
                .username(user.getUsername())
                .roles(roles)
                .build();
    }
}
