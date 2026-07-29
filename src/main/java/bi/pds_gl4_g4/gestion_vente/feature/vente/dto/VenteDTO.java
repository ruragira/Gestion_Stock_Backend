package bi.pds_gl4_g4.gestion_vente.feature.vente.dto;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonFormat;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;


public class VenteDTO {

    private Integer id;

    @NotNull
    private Integer quantite;

    @NotNull
    @Digits(integer = 10, fraction = 2)
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    @Schema(type = "string", example = "32.08")
    private BigDecimal total;

    @NotNull
    private Integer produit;

    @NotNull
    private Integer commande;

    public Integer getId() {
        return id;
    }

    public void setId(final Integer id) {
        this.id = id;
    }

    public Integer getQuantite() {
        return quantite;
    }

    public void setQuantite(final Integer quantite) {
        this.quantite = quantite;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(final BigDecimal total) {
        this.total = total;
    }

    public Integer getProduit() {
        return produit;
    }

    public void setProduit(final Integer produit) {
        this.produit = produit;
    }

    public Integer getCommande() {
        return commande;
    }

    public void setCommande(final Integer commande) {
        this.commande = commande;
    }

}
