package bi.pds_gl4_g4.gestion_vente.feature.permission.service;

import java.util.List;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import bi.pds_gl4_g4.gestion_vente.events.BeforeDeletePermission;
import bi.pds_gl4_g4.gestion_vente.feature.permission.dto.PermissionDTO;
import bi.pds_gl4_g4.gestion_vente.feature.permission.entity.Permission;
import bi.pds_gl4_g4.gestion_vente.feature.permission.repository.PermissionRepository;
import bi.pds_gl4_g4.gestion_vente.util.NotFoundException;


@Service
public class PermissionService {

    private final PermissionRepository permissionRepository;
    private final ApplicationEventPublisher publisher;

    public PermissionService(final PermissionRepository permissionRepository,
            final ApplicationEventPublisher publisher) {
        this.permissionRepository = permissionRepository;
        this.publisher = publisher;
    }

    public List<PermissionDTO> findAll() {
        final List<Permission> permissions = permissionRepository.findAll(Sort.by("id"));
        return permissions.stream()
                .map(permission -> mapToDTO(permission, new PermissionDTO()))
                .toList();
    }

    public PermissionDTO get(final Integer id) {
        return permissionRepository.findById(id)
                .map(permission -> mapToDTO(permission, new PermissionDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public PermissionDTO create(final PermissionDTO permissionDTO) {
        final Permission permission = new Permission();
        mapToEntity(permissionDTO, permission);
        final Permission saved = permissionRepository.save(permission);
        return mapToDTO(saved, new PermissionDTO());
    }

    public PermissionDTO update(final Integer id, final PermissionDTO permissionDTO) {
        final Permission permission = permissionRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(permissionDTO, permission);
        final Permission saved = permissionRepository.save(permission);
        return mapToDTO(saved, new PermissionDTO());
    }

    public void delete(final Integer id) {
        final Permission permission = permissionRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        publisher.publishEvent(new BeforeDeletePermission(id));
        permissionRepository.delete(permission);
    }

    private PermissionDTO mapToDTO(final Permission permission, final PermissionDTO permissionDTO) {
        permissionDTO.setId(permission.getId());
        permissionDTO.setNom(permission.getNom());
        return permissionDTO;
    }

    private Permission mapToEntity(final PermissionDTO permissionDTO, final Permission permission) {
        permission.setNom(permissionDTO.getNom());
        return permission;
    }

}
