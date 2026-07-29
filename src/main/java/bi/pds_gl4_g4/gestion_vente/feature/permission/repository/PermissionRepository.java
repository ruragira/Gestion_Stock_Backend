package bi.pds_gl4_g4.gestion_vente.feature.permission.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import bi.pds_gl4_g4.gestion_vente.feature.permission.entity.Permission;


public interface PermissionRepository extends JpaRepository<Permission, Integer> {
}
