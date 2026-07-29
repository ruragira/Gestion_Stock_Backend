package bi.pds_gl4_g4.gestion_vente.feature.produits.dto;

import bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.dto.UtilisateurDTO;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonFormat;

import bi.pds_gl4_g4.gestion_vente.feature.categorie.dto.CategorieDTO;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class OutProduitDTO {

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

    @NotNull
    private Integer quantite;

    @NotNull
    private Integer delais;

    @NotNull
    private UtilisateurDTO utilisateur;

    private CategorieDTO categorie;
}
