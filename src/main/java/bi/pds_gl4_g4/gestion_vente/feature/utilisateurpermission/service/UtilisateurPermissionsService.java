package bi.pds_gl4_g4.gestion_vente.feature.utilisateurpermission.service;

import bi.pds_gl4_g4.gestion_vente.feature.permission.dto.PermissionDTO;
import bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.dto.UtilisateurDTO;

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

    public UtilisateurPermissionsDTO create(final UtilisateurPermissionsDTO utilisateurPermissionsDTO) {
        final UtilisateurPermissions utilisateurPermissions = new UtilisateurPermissions();
        mapToEntity(utilisateurPermissionsDTO, utilisateurPermissions);
        String username = org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication().getName();
        Utilisateur currentUtilisateur = utilisateurRepository.findByUsername(username).orElseThrow(NotFoundException::new);
        utilisateurPermissions.setUtilisateur(currentUtilisateur);
        final UtilisateurPermissions saved = utilisateurPermissionsRepository.save(utilisateurPermissions);
        return mapToDTO(saved, new UtilisateurPermissionsDTO());
    }

    public UtilisateurPermissionsDTO update(final Integer id, final UtilisateurPermissionsDTO utilisateurPermissionsDTO) {
        final UtilisateurPermissions utilisateurPermissions = utilisateurPermissionsRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(utilisateurPermissionsDTO, utilisateurPermissions);
        final UtilisateurPermissions saved = utilisateurPermissionsRepository.save(utilisateurPermissions);
        return mapToDTO(saved, new UtilisateurPermissionsDTO());
    }

    public void delete(final Integer id) {
        final UtilisateurPermissions utilisateurPermissions = utilisateurPermissionsRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        utilisateurPermissionsRepository.delete(utilisateurPermissions);
    }

    private UtilisateurPermissionsDTO mapToDTO(final UtilisateurPermissions utilisateurPermissions,
            final UtilisateurPermissionsDTO utilisateurPermissionsDTO) {
        utilisateurPermissionsDTO.setId(utilisateurPermissions.getId());
        if (utilisateurPermissions.getUtilisateur() != null) {
            UtilisateurDTO nestedDTO = new UtilisateurDTO();
            nestedDTO.setId(utilisateurPermissions.getUtilisateur().getId());
            utilisateurPermissionsDTO.setUtilisateur(nestedDTO);
        } else {
            utilisateurPermissionsDTO.setUtilisateur(null);
        }
        if (utilisateurPermissions.getPermission() != null) {
            PermissionDTO nestedDTO = new PermissionDTO();
            nestedDTO.setId(utilisateurPermissions.getPermission().getId());
            utilisateurPermissionsDTO.setPermission(nestedDTO);
        } else {
            utilisateurPermissionsDTO.setPermission(null);
        }
        return utilisateurPermissionsDTO;
    }

    private UtilisateurPermissions mapToEntity(
            final UtilisateurPermissionsDTO utilisateurPermissionsDTO,
            final UtilisateurPermissions utilisateurPermissions) {

        final Permission permission = (utilisateurPermissionsDTO.getPermission() == null || utilisateurPermissionsDTO.getPermission().getId() == null) ? null : permissionRepository.findById(utilisateurPermissionsDTO.getPermission().getId())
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
