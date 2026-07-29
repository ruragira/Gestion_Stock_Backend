package bi.pds_gl4_g4.gestion_vente.feature.vente.dto;

import bi.pds_gl4_g4.gestion_vente.feature.produits.dto.ProduitDTO;
import bi.pds_gl4_g4.gestion_vente.feature.commande.dto.CommandeDTO;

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
    private ProduitDTO produit;

    @NotNull
    private CommandeDTO commande;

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

    public ProduitDTO getProduit() {
        return produit;
    }

    public void setProduit(final ProduitDTO produit) {
        this.produit = produit;
    }

    public CommandeDTO getCommande() {
        return commande;
    }

    public void setCommande(final CommandeDTO commande) {
        this.commande = commande;
    }

}
