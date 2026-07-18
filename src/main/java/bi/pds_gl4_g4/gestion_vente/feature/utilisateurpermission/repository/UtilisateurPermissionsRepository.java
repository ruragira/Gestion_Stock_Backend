package bi.pds_gl4_g4.gestion_vente.feature.utilisateurpermission.repository;

import bi.pds_gl4_g4.gestion_vente.feature.utilisateurpermission.entity.UtilisateurPermissions;
import org.springframework.data.jpa.repository.JpaRepository;


public interface UtilisateurPermissionsRepository extends JpaRepository<UtilisateurPermissions, Integer> {

    UtilisateurPermissions findFirstByUtilisateurId(Integer id);

    UtilisateurPermissions findFirstByPermissionId(Integer id);

}
