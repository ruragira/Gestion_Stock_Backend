package bi.pds_gl4_g4.gestion_vente.feature.stock.dto;

import bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.dto.UtilisateurDTO;
import bi.pds_gl4_g4.gestion_vente.feature.produits.dto.ProduitDTO;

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
    private ProduitDTO produit;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private UtilisateurDTO utilisateur;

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

    public ProduitDTO getProduit() {
        return produit;
    }

    public void setProduit(final ProduitDTO produit) {
        this.produit = produit;
    }

    public UtilisateurDTO getUtilisateur() {
        return utilisateur;
    }

    public void setUtilisateur(final UtilisateurDTO utilisateur) {
        this.utilisateur = utilisateur;
    }

}
