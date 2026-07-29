package bi.pds_gl4_g4.gestion_vente.service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bi.pds_gl4_g4.gestion_vente.domain.Role;
import bi.pds_gl4_g4.gestion_vente.exception.ResourceNotFoundException;
import bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.entity.Utilisateur;
import bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.repository.UtilisateurRepository;
import bi.pds_gl4_g4.gestion_vente.model.UserResponse;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {


    private final UtilisateurRepository userRepository;

    public List<UserResponse> getAllUsers() {
        return userRepository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public UserResponse getUserById(Long id) {
        Utilisateur user = userRepository.findById(Math.toIntExact(id))
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
        return toResponse(user);
    }

    public UserResponse getUserByUsername(String username) {
        Utilisateur user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + username));
        return toResponse(user);
    }

    @Transactional
    public UserResponse updateRoles(Long id, Set<Role> roles) {
        Utilisateur user = userRepository.findById(Math.toIntExact(id))
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
       // user.setRoles(roles);
        userRepository.save(user);
        return toResponse(user);
    }

    @Transactional
    public UserResponse setEnabled(Long id, boolean enabled) {
        Utilisateur user = userRepository.findById(Math.toIntExact(id))
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
        //user.setEnabled(enabled);
        userRepository.save(user);
        return toResponse(user);
    }

    @Transactional
    public void deleteUser(Long id) {
        if (!userRepository.existsById(Math.toIntExact(id))) {
            throw new ResourceNotFoundException("User not found with id: " + id);
        }
        userRepository.deleteById(Math.toIntExact(id));
    }

    private UserResponse toResponse(Utilisateur user) {
        return UserResponse.builder()
                .id(Long.valueOf(user.getId()))
                .username(user.getUsername())
//                .email(user.getEmail())
//                .enabled(user.isEnabled())
//                .roles(user.getRoles().stream().map(Enum::name).collect(Collectors.toSet()))
//                .createdAt(user.getCreatedAt())
                .build();
    }
}
