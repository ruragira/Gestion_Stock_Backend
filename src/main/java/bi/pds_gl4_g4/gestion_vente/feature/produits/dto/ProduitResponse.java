package bi.pds_gl4_g4.gestion_vente.feature.produits.dto;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

import bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.dto.UtilisateurDTO;
import bi.pds_gl4_g4.gestion_vente.feature.categorie.dto.CategorieDTO;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * ProduitResponse
 */
@Data

@JsonInclude(Include.NON_NULL)
public class ProduitResponse {

    private Integer id;
    private String nom;
    private String icon;
    private String description;
    private CategorieDTO categorie;
     private Integer delais;
     private BigDecimal prixUnitaire;
    private UtilisateurDTO utilisateur;


}