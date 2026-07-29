package bi.pds_gl4_g4.gestion_vente.security;

import bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.entity.Utilisateur;
import bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.repository.UtilisateurRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UtilisateurRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Utilisateur user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Utilisateur introuvable : " + username));

        Set<SimpleGrantedAuthority> authorities = new HashSet<>();

        // Rôles issus des groupes
        if (user.getUtilisateurUtilisateurGroupeses() != null) {
            user.getUtilisateurUtilisateurGroupeses().stream()
                    .filter(ug -> ug.getGroupe() != null)
                    .map(ug -> new SimpleGrantedAuthority("ROLE_" + ug.getGroupe().getNom().toUpperCase()))
                    .forEach(authorities::add);
        }

        // Permissions directes
        if (user.getUtilisateurUtilisateurPermissionses() != null) {
            user.getUtilisateurUtilisateurPermissionses().stream()
                    .filter(up -> up.getPermission() != null)
                    .map(up -> new SimpleGrantedAuthority(up.getPermission().getNom().toUpperCase()))
                    .forEach(authorities::add);
        }

        // Aucun rôle défini → rôle par défaut
        if (authorities.isEmpty()) {
            authorities.add(new SimpleGrantedAuthority("ROLE_USER"));
        }

        return User.builder()
                .username(user.getUsername())
                .password(user.getMotDePasse())
                .disabled(!user.isEnabled())
                .authorities(authorities)
                .build();
    }
}
