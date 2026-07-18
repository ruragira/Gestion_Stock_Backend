package bi.pds_gl4_g4.gestion_vente.feature.permission.repository;

import bi.pds_gl4_g4.gestion_vente.feature.permission.entity.Permission;
import org.springframework.data.jpa.repository.JpaRepository;


public interface PermissionRepository extends JpaRepository<Permission, Integer> {
}
