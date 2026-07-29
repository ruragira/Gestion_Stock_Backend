package bi.pds_gl4_g4.gestion_vente.feature.groupepermission.service;

import bi.pds_gl4_g4.gestion_vente.feature.permission.dto.PermissionDTO;
import bi.pds_gl4_g4.gestion_vente.feature.groupe.dto.GroupeDTO;

import java.util.List;

import org.springframework.context.event.EventListener;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import bi.pds_gl4_g4.gestion_vente.events.BeforeDeleteGroupe;
import bi.pds_gl4_g4.gestion_vente.events.BeforeDeletePermission;
import bi.pds_gl4_g4.gestion_vente.feature.groupe.entity.Groupe;
import bi.pds_gl4_g4.gestion_vente.feature.groupe.repository.GroupeRepository;
import bi.pds_gl4_g4.gestion_vente.feature.groupepermission.dto.GroupePermissionsDTO;
import bi.pds_gl4_g4.gestion_vente.feature.groupepermission.entity.GroupePermissions;
import bi.pds_gl4_g4.gestion_vente.feature.groupepermission.repository.GroupePermissionsRepository;
import bi.pds_gl4_g4.gestion_vente.feature.permission.entity.Permission;
import bi.pds_gl4_g4.gestion_vente.feature.permission.repository.PermissionRepository;
import bi.pds_gl4_g4.gestion_vente.util.NotFoundException;
import bi.pds_gl4_g4.gestion_vente.util.ReferencedException;


@Service
public class GroupePermissionsService {

    private final GroupePermissionsRepository groupePermissionsRepository;
    private final GroupeRepository groupeRepository;
    private final PermissionRepository permissionRepository;

    public GroupePermissionsService(final GroupePermissionsRepository groupePermissionsRepository,
            final GroupeRepository groupeRepository,
            final PermissionRepository permissionRepository) {
        this.groupePermissionsRepository = groupePermissionsRepository;
        this.groupeRepository = groupeRepository;
        this.permissionRepository = permissionRepository;
    }

    public List<GroupePermissionsDTO> findAll() {
        final List<GroupePermissions> groupePermissionses = groupePermissionsRepository.findAll(Sort.by("id"));
        return groupePermissionses.stream()
                .map(groupePermissions -> mapToDTO(groupePermissions, new GroupePermissionsDTO()))
                .toList();
    }

    public GroupePermissionsDTO get(final Integer id) {
        return groupePermissionsRepository.findById(id)
                .map(groupePermissions -> mapToDTO(groupePermissions, new GroupePermissionsDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public GroupePermissionsDTO create(final GroupePermissionsDTO groupePermissionsDTO) {
        final GroupePermissions groupePermissions = new GroupePermissions();
        mapToEntity(groupePermissionsDTO, groupePermissions);
        final GroupePermissions saved = groupePermissionsRepository.save(groupePermissions);
        return mapToDTO(saved, new GroupePermissionsDTO());
    }

    public GroupePermissionsDTO update(final Integer id, final GroupePermissionsDTO groupePermissionsDTO) {
        final GroupePermissions groupePermissions = groupePermissionsRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(groupePermissionsDTO, groupePermissions);
        final GroupePermissions saved = groupePermissionsRepository.save(groupePermissions);
        return mapToDTO(saved, new GroupePermissionsDTO());
    }

    public void delete(final Integer id) {
        final GroupePermissions groupePermissions = groupePermissionsRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        groupePermissionsRepository.delete(groupePermissions);
    }

    private GroupePermissionsDTO mapToDTO(final GroupePermissions groupePermissions,
            final GroupePermissionsDTO groupePermissionsDTO) {
        groupePermissionsDTO.setId(groupePermissions.getId());
        if (groupePermissions.getGroupe() != null) {
            GroupeDTO nestedDTO = new GroupeDTO();
            nestedDTO.setId(groupePermissions.getGroupe().getId());
            groupePermissionsDTO.setGroupe(nestedDTO);
        } else {
            groupePermissionsDTO.setGroupe(null);
        }
        if (groupePermissions.getPermission() != null) {
            PermissionDTO nestedDTO = new PermissionDTO();
            nestedDTO.setId(groupePermissions.getPermission().getId());
            groupePermissionsDTO.setPermission(nestedDTO);
        } else {
            groupePermissionsDTO.setPermission(null);
        }
        return groupePermissionsDTO;
    }

    private GroupePermissions mapToEntity(final GroupePermissionsDTO groupePermissionsDTO,
            final GroupePermissions groupePermissions) {
        final Groupe groupe = (groupePermissionsDTO.getGroupe() == null || groupePermissionsDTO.getGroupe().getId() == null) ? null : groupeRepository.findById(groupePermissionsDTO.getGroupe().getId())
                .orElseThrow(() -> new NotFoundException("groupe not found"));
        groupePermissions.setGroupe(groupe);
        final Permission permission = (groupePermissionsDTO.getPermission() == null || groupePermissionsDTO.getPermission().getId() == null) ? null : permissionRepository.findById(groupePermissionsDTO.getPermission().getId())
                .orElseThrow(() -> new NotFoundException("permission not found"));
        groupePermissions.setPermission(permission);
        return groupePermissions;
    }

    @EventListener(BeforeDeleteGroupe.class)
    public void on(final BeforeDeleteGroupe event) {
        final ReferencedException referencedException = new ReferencedException();
        final GroupePermissions groupeGroupePermissions = groupePermissionsRepository.findFirstByGroupeId(event.getId());
        if (groupeGroupePermissions != null) {
            referencedException.setKey("groupe.groupePermissions.groupe.referenced");
            referencedException.addParam(groupeGroupePermissions.getId());
            throw referencedException;
        }
    }

    @EventListener(BeforeDeletePermission.class)
    public void on(final BeforeDeletePermission event) {
        final ReferencedException referencedException = new ReferencedException();
        final GroupePermissions permissionGroupePermissions = groupePermissionsRepository.findFirstByPermissionId(event.getId());
        if (permissionGroupePermissions != null) {
            referencedException.setKey("permission.groupePermissions.permission.referenced");
            referencedException.addParam(permissionGroupePermissions.getId());
            throw referencedException;
        }
    }

}
