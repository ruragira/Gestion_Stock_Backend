package bi.pds_gl4_g4.gestion_vente.feature.utilisateurpermission.service;

import java.util.List;

import org.springframework.context.event.EventListener;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import bi.pds_gl4_g4.gestion_vente.events.BeforeDeletePermission;
import bi.pds_gl4_g4.gestion_vente.events.BeforeDeleteUtilisateur;
import bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.entity.Utilisateur;
import bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.repository.UtilisateurRepository;
import bi.pds_gl4_g4.gestion_vente.feature.permission.entity.Permission;
import bi.pds_gl4_g4.gestion_vente.feature.permission.repository.PermissionRepository;
import bi.pds_gl4_g4.gestion_vente.feature.utilisateurpermission.dto.UtilisateurPermissionsDTO;
import bi.pds_gl4_g4.gestion_vente.feature.utilisateurpermission.entity.UtilisateurPermissions;
import bi.pds_gl4_g4.gestion_vente.feature.utilisateurpermission.repository.UtilisateurPermissionsRepository;
import bi.pds_gl4_g4.gestion_vente.util.NotFoundException;
import bi.pds_gl4_g4.gestion_vente.util.ReferencedException;


@Service
public class UtilisateurPermissionsService {

    private final UtilisateurPermissionsRepository utilisateurPermissionsRepository;
    private final UtilisateurRepository utilisateurRepository;
    private final PermissionRepository permissionRepository;

    public UtilisateurPermissionsService(
            final UtilisateurPermissionsRepository utilisateurPermissionsRepository,
            final UtilisateurRepository utilisateurRepository,
            final PermissionRepository permissionRepository) {
        this.utilisateurPermissionsRepository = utilisateurPermissionsRepository;
        this.utilisateurRepository = utilisateurRepository;
        this.permissionRepository = permissionRepository;
    }

    public List<UtilisateurPermissionsDTO> findAll() {
        final List<UtilisateurPermissions> utilisateurPermissionses = utilisateurPermissionsRepository.findAll(Sort.by("id"));
        return utilisateurPermissionses.stream()
                .map(utilisateurPermissions -> mapToDTO(utilisateurPermissions, new UtilisateurPermissionsDTO()))
                .toList();
    }

    public UtilisateurPermissionsDTO get(final Integer id) {
        return utilisateurPermissionsRepository.findById(id)
                .map(utilisateurPermissions -> mapToDTO(utilisateurPermissions, new UtilisateurPermissionsDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public Integer create(final UtilisateurPermissionsDTO utilisateurPermissionsDTO) {
        final UtilisateurPermissions utilisateurPermissions = new UtilisateurPermissions();
        mapToEntity(utilisateurPermissionsDTO, utilisateurPermissions);
        String username = org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication().getName();
        Utilisateur currentUtilisateur = utilisateurRepository.findByUsername(username).orElseThrow(NotFoundException::new);
        utilisateurPermissions.setUtilisateur(currentUtilisateur);
        return utilisateurPermissionsRepository.save(utilisateurPermissions).getId();
    }

    public void update(final Integer id,
            final UtilisateurPermissionsDTO utilisateurPermissionsDTO) {
        final UtilisateurPermissions utilisateurPermissions = utilisateurPermissionsRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(utilisateurPermissionsDTO, utilisateurPermissions);
        utilisateurPermissionsRepository.save(utilisateurPermissions);
    }

    public void delete(final Integer id) {
        final UtilisateurPermissions utilisateurPermissions = utilisateurPermissionsRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        utilisateurPermissionsRepository.delete(utilisateurPermissions);
    }

    private UtilisateurPermissionsDTO mapToDTO(final UtilisateurPermissions utilisateurPermissions,
            final UtilisateurPermissionsDTO utilisateurPermissionsDTO) {
        utilisateurPermissionsDTO.setId(utilisateurPermissions.getId());
        utilisateurPermissionsDTO.setUtilisateur(utilisateurPermissions.getUtilisateur() == null ? null : utilisateurPermissions.getUtilisateur().getId());
        utilisateurPermissionsDTO.setPermission(utilisateurPermissions.getPermission() == null ? null : utilisateurPermissions.getPermission().getId());
        return utilisateurPermissionsDTO;
    }

    private UtilisateurPermissions mapToEntity(
            final UtilisateurPermissionsDTO utilisateurPermissionsDTO,
            final UtilisateurPermissions utilisateurPermissions) {

        final Permission permission = utilisateurPermissionsDTO.getPermission() == null ? null : permissionRepository.findById(utilisateurPermissionsDTO.getPermission())
                .orElseThrow(() -> new NotFoundException("permission not found"));
        utilisateurPermissions.setPermission(permission);
        return utilisateurPermissions;
    }

    @EventListener(BeforeDeleteUtilisateur.class)
    public void on(final BeforeDeleteUtilisateur event) {
        final ReferencedException referencedException = new ReferencedException();
        final UtilisateurPermissions utilisateurUtilisateurPermissions = utilisateurPermissionsRepository.findFirstByUtilisateurId(event.getId());
        if (utilisateurUtilisateurPermissions != null) {
            referencedException.setKey("utilisateur.utilisateurPermissions.utilisateur.referenced");
            referencedException.addParam(utilisateurUtilisateurPermissions.getId());
            throw referencedException;
        }
    }

    @EventListener(BeforeDeletePermission.class)
    public void on(final BeforeDeletePermission event) {
        final ReferencedException referencedException = new ReferencedException();
        final UtilisateurPermissions permissionUtilisateurPermissions = utilisateurPermissionsRepository.findFirstByPermissionId(event.getId());
        if (permissionUtilisateurPermissions != null) {
            referencedException.setKey("permission.utilisateurPermissions.permission.referenced");
            referencedException.addParam(permissionUtilisateurPermissions.getId());
            throw referencedException;
        }
    }

}
