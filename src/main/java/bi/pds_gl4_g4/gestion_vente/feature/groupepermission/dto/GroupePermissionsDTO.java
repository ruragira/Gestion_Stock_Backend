package bi.pds_gl4_g4.gestion_vente.feature.groupepermission.dto;

import jakarta.validation.constraints.NotNull;


public class GroupePermissionsDTO {

    private Integer id;

    @NotNull
    private Integer groupe;

    @NotNull
    private Integer permission;

    public Integer getId() {
        return id;
    }

    public void setId(final Integer id) {
        this.id = id;
    }

    public Integer getGroupe() {
        return groupe;
    }

    public void setGroupe(final Integer groupe) {
        this.groupe = groupe;
    }

    public Integer getPermission() {
        return permission;
    }

    public void setPermission(final Integer permission) {
        this.permission = permission;
    }

}
