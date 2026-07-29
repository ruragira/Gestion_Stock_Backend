package bi.pds_gl4_g4.gestion_vente.feature.utilisateurpermission.dto;

import bi.pds_gl4_g4.gestion_vente.feature.permission.dto.PermissionDTO;
import bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.dto.UtilisateurDTO;

import jakarta.validation.constraints.NotNull;
import com.fasterxml.jackson.annotation.JsonProperty;

public class UtilisateurPermissionsDTO {

    private Integer id;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private UtilisateurDTO utilisateur;

    @NotNull
    private PermissionDTO permission;

    public Integer getId() {
        return id;
    }

    public void setId(final Integer id) {
        this.id = id;
    }

    public UtilisateurDTO getUtilisateur() {
        return utilisateur;
    }

    public void setUtilisateur(final UtilisateurDTO utilisateur) {
        this.utilisateur = utilisateur;
    }

    public PermissionDTO getPermission() {
        return permission;
    }

    public void setPermission(final PermissionDTO permission) {
        this.permission = permission;
    }

}
