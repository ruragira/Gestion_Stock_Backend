package bi.pds_gl4_g4.gestion_vente.model;

import jakarta.validation.constraints.NotNull;


public class UtilisateurPermissionsDTO {

    private Integer id;

    @NotNull
    private Integer utilisateur;

    @NotNull
    private Integer permission;

    public Integer getId() {
        return id;
    }

    public void setId(final Integer id) {
        this.id = id;
    }

    public Integer getUtilisateur() {
        return utilisateur;
    }

    public void setUtilisateur(final Integer utilisateur) {
        this.utilisateur = utilisateur;
    }

    public Integer getPermission() {
        return permission;
    }

    public void setPermission(final Integer permission) {
        this.permission = permission;
    }

}
