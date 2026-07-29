package bi.pds_gl4_g4.gestion_vente.feature.stock.dto;

import java.time.LocalDate;
import java.time.OffsetDateTime;

import jakarta.validation.constraints.NotNull;
import com.fasterxml.jackson.annotation.JsonProperty;

public class StockDTO {

    private Integer id;

    @NotNull
    private OffsetDateTime dateEntree;

    @NotNull
    private Integer quantiteInitiale;

    @NotNull
    private Integer quantite;

    private LocalDate dateExpiration;

    @NotNull
    private Integer produit;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Integer utilisateur;

    public Integer getId() {
        return id;
    }

    public void setId(final Integer id) {
        this.id = id;
    }

    public OffsetDateTime getDateEntree() {
        return dateEntree;
    }

    public void setDateEntree(final OffsetDateTime dateEntree) {
        this.dateEntree = dateEntree;
    }

    public Integer getQuantiteInitiale() {
        return quantiteInitiale;
    }

    public void setQuantiteInitiale(final Integer quantiteInitiale) {
        this.quantiteInitiale = quantiteInitiale;
    }

    public Integer getQuantite() {
        return quantite;
    }

    public void setQuantite(final Integer quantite) {
        this.quantite = quantite;
    }

    public LocalDate getDateExpiration() {
        return dateExpiration;
    }

    public void setDateExpiration(final LocalDate dateExpiration) {
        this.dateExpiration = dateExpiration;
    }

    public Integer getProduit() {
        return produit;
    }

    public void setProduit(final Integer produit) {
        this.produit = produit;
    }

    public Integer getUtilisateur() {
        return utilisateur;
    }

    public void setUtilisateur(final Integer utilisateur) {
        this.utilisateur = utilisateur;
    }

}
