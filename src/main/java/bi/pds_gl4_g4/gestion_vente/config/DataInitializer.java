package bi.pds_gl4_g4.gestion_vente.config;


import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.entity.Utilisateur;
import bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.repository.UtilisateurRepository;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UtilisateurRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (!userRepository.existsByUsername("admin")) {
            Utilisateur admin = Utilisateur.builder()
                    .nom("admin")
                    .prenom("admin")
                    .username("admin")
                    .telephone("123456789")
                    //.email("admin@example.com")
                    .motDePasse(passwordEncoder.encode("Admin@123"))
                    //.enabled(true)
                    //.roles(Set.of(Role.ROLE_ADMIN, Role.ROLE_USER))
                    .build();
            userRepository.save(admin);
            System.out.println(">>> Default admin user created (username: admin / password: Admin@123) — change this in production!");
        }
    }
}
