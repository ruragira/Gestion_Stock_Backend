package bi.pds_gl4_g4.gestion_vente.service;

import bi.pds_gl4_g4.gestion_vente.domain.Role;
import bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.entity.Utilisateur;
import bi.pds_gl4_g4.gestion_vente.exception.BadRequestException;
import bi.pds_gl4_g4.gestion_vente.model.AuthResponse;
import bi.pds_gl4_g4.gestion_vente.model.LoginRequest;
import bi.pds_gl4_g4.gestion_vente.model.RegisterRequest;
import bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.repository.UtilisateurRepository;
import bi.pds_gl4_g4.gestion_vente.security.CustomUserDetailsService;
import bi.pds_gl4_g4.gestion_vente.security.JwtUtil;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Set;

@Service
//@RequiredArgsConstructor
public class AuthService {

    private final UtilisateurRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final CustomUserDetailsService userDetailsService;
    private final JwtUtil jwtUtil;

    public AuthService(UtilisateurRepository userRepository, PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager, CustomUserDetailsService userDetailsService, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.userDetailsService = userDetailsService;
        this.jwtUtil = jwtUtil;
    }


    @Transactional
    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new BadRequestException("Username is already taken");
        }
        if (userRepository.existsByUsername(request.getEmail())) {
            throw new BadRequestException("Email is already in use");
        }

        Set<Role> roles = new HashSet<>();
        roles.add(Role.ROLE_USER);

        Utilisateur user = Utilisateur.builder()
                .username(request.getUsername())
                //.email(request.getEmail())
                .motDePasse(passwordEncoder.encode(request.getPassword()))
                //.enabled(true)
               // .roles(roles)
                .build();

        userRepository.save(user);

        return buildAuthResponse(user);
    }

    public AuthResponse login(LoginRequest request) {
        // Throws BadCredentialsException (handled globally -> 401) on bad creds,
        // and DisabledException if the account has been deactivated.

    Authentication auth=    authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );
        System.out.println("Authentification réussie pour l'utilisateur : {}"+auth.getName());
        Utilisateur user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new BadRequestException("Invalid username or password"));

        return buildAuthResponse(user);
    }

    private AuthResponse buildAuthResponse(Utilisateur user) {
        UserDetails userDetails = userDetailsService.loadUserByUsername(user.getUsername());
        String token = jwtUtil.generateToken(userDetails);
        Set<String> roles = new HashSet<>();

        // Rôles issus des groupes
        user.getUtilisateurUtilisateurGroupeses().stream()
                .map(ug -> ug.getGroupe().getNom()) // adapte selon le nom réel du getter
                .forEach(roles::add);

        // Rôles issus des permissions directes
        user.getUtilisateurUtilisateurPermissionses().stream()
                .map(up -> up.getPermission().getNom()) // adapte selon le nom réel du getter
                .forEach(roles::add);
        return AuthResponse.builder()
                .token(token)
                .tokenType("Bearer")
                .userId(Long.valueOf(user.getId()))
                .username(user.getUsername())
                .roles(roles)
                .build();
    }
}
