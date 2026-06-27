package bi.pds_gl4_g4.gestion_vente.model;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;


public class CategorieDTO {

    private Integer id;

    @NotNull
    @Size(max = 100)
    private String nom;

    private String description;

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

    public String getDescription() {
        return description;
    }

    public void setDescription(final String description) {
        this.description = description;
    }

}
