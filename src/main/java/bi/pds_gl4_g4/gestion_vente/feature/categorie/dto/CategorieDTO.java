package bi.pds_gl4_g4.gestion_vente.feature.categorie.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Data
//@RequiredArgsConstructor
//@NoArgsConstructor

@JsonInclude(content = Include.NON_NULL)
public class CategorieDTO {

    private Integer id;

    @NotNull
    @Size(max = 100)
    private String nom;

    private String description;

    public CategorieDTO(String nom, String description) {
        this.nom = nom;
        this.description = description;
    }

    public CategorieDTO() {
        this.nom = nom;
        this.description = description;
    }
}
