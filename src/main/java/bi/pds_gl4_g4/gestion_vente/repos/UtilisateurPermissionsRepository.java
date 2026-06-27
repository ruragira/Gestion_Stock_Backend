package bi.pds_gl4_g4.gestion_vente.repos;

import bi.pds_gl4_g4.gestion_vente.domain.UtilisateurPermissions;
import org.springframework.data.jpa.repository.JpaRepository;


public interface UtilisateurPermissionsRepository extends JpaRepository<UtilisateurPermissions, Integer> {

    UtilisateurPermissions findFirstByUtilisateurId(Integer id);

    UtilisateurPermissions findFirstByPermissionId(Integer id);

}
