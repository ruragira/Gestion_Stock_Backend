package bi.pds_gl4_g4.gestion_vente.feature.groupepermission.dto;

import bi.pds_gl4_g4.gestion_vente.feature.permission.dto.PermissionDTO;
import bi.pds_gl4_g4.gestion_vente.feature.groupe.dto.GroupeDTO;

import jakarta.validation.constraints.NotNull;


public class GroupePermissionsDTO {

    private Integer id;

    @NotNull
    private GroupeDTO groupe;

    @NotNull
    private PermissionDTO permission;

    public Integer getId() {
        return id;
    }

    public void setId(final Integer id) {
        this.id = id;
    }

    public GroupeDTO getGroupe() {
        return groupe;
    }

    public void setGroupe(final GroupeDTO groupe) {
        this.groupe = groupe;
    }

    public PermissionDTO getPermission() {
        return permission;
    }

    public void setPermission(final PermissionDTO permission) {
        this.permission = permission;
    }

}
