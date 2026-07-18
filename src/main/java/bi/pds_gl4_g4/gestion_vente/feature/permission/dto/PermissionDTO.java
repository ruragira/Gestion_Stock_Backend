package bi.pds_gl4_g4.gestion_vente.feature.permission.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;


public class PermissionDTO {

    private Integer id;

    @NotNull
    @Size(max = 100)
    private String nom;

    public Integer getId() {
        return id;
    }

    public void setId(final Integer id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(final String nom) {
        this.nom = nom;
    }

}
