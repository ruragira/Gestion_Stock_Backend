package bi.pds_gl4_g4.gestion_vente.feature.utilisateurpermission.dto;

import jakarta.validation.constraints.NotNull;
import com.fasterxml.jackson.annotation.JsonProperty;

public class UtilisateurPermissionsDTO {

    private Integer id;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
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
