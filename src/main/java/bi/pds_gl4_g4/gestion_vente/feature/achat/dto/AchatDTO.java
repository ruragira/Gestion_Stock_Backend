package bi.pds_gl4_g4.gestion_vente.feature.achat.dto;

import bi.pds_gl4_g4.gestion_vente.feature.produits.dto.ProduitDTO;
import bi.pds_gl4_g4.gestion_vente.feature.fournisseur.dto.FournisseurDTO;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;


public class AchatDTO {

    private Integer id;

    @NotNull
    private OffsetDateTime dateAchat;

    @NotNull
    private Integer quantite;

    @NotNull
    @Digits(integer = 10, fraction = 2)
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    @Schema(type = "string", example = "93.08")
    private BigDecimal prixTotal;

    @NotNull
    private ProduitDTO produit;

    @NotNull
    private FournisseurDTO fournisseur;

    public Integer getId() {
        return id;
    }

    public void setId(final Integer id) {
        this.id = id;
    }

    public OffsetDateTime getDateAchat() {
        return dateAchat;
    }

    public void setDateAchat(final OffsetDateTime dateAchat) {
        this.dateAchat = dateAchat;
    }

    public Integer getQuantite() {
        return quantite;
    }

    public void setQuantite(final Integer quantite) {
        this.quantite = quantite;
    }

    public BigDecimal getPrixTotal() {
        return prixTotal;
    }

    public void setPrixTotal(final BigDecimal prixTotal) {
        this.prixTotal = prixTotal;
    }

    public ProduitDTO getProduit() {
        return produit;
    }

    public void setProduit(final ProduitDTO produit) {
        this.produit = produit;
    }

    public FournisseurDTO getFournisseur() {
        return fournisseur;
    }

    public void setFournisseur(final FournisseurDTO fournisseur) {
        this.fournisseur = fournisseur;
    }

}
