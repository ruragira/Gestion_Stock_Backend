package bi.pds_gl4_g4.gestion_vente.feature.groupepermission.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import bi.pds_gl4_g4.gestion_vente.feature.groupepermission.entity.GroupePermissions;


public interface GroupePermissionsRepository extends JpaRepository<GroupePermissions, Integer> {

    GroupePermissions findFirstByGroupeId(Integer id);

    GroupePermissions findFirstByPermissionId(Integer id);

}
