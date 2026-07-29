package bi.pds_gl4_g4.gestion_vente.feature.produits.dto;

import bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.dto.UtilisateurDTO;
import bi.pds_gl4_g4.gestion_vente.feature.categorie.dto.CategorieDTO;
import bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.dto.UtilisateurDTO;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonFormat;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class ProduitDTO {

    private Integer id;

    @NotNull
    @Size(max = 100)
    private String nom;

    private String icon;
    private String description;

    @NotNull
    @Digits(integer = 10, fraction = 2)
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    @Schema(type = "string", example = "96.08")
    private BigDecimal prixUnitaire;

<<<<<<< HEAD
    private Integer quantite;
=======
    private Integer quantite = 0;
>>>>>>> main

    @NotNull
    private Integer delais;

    @NotNull
    private CategorieDTO categorie;

<<<<<<< HEAD
    // @NotNull
    // private Integer utilisateur;

    private CategorieDTO categorieDTO;
=======
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
>>>>>>> main
    private UtilisateurDTO utilisateur;
}
