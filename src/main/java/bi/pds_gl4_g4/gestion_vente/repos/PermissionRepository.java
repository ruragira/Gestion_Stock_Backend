package bi.pds_gl4_g4.gestion_vente.repos;

import bi.pds_gl4_g4.gestion_vente.domain.Permission;
import org.springframework.data.jpa.repository.JpaRepository;


public interface PermissionRepository extends JpaRepository<Permission, Integer> {
}
