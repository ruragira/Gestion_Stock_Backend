package bi.pds_gl4_g4.gestion_vente.repos;

import bi.pds_gl4_g4.gestion_vente.domain.GroupePermissions;
import org.springframework.data.jpa.repository.JpaRepository;


public interface GroupePermissionsRepository extends JpaRepository<GroupePermissions, Integer> {

    GroupePermissions findFirstByGroupeId(Integer id);

    GroupePermissions findFirstByPermissionId(Integer id);

}
