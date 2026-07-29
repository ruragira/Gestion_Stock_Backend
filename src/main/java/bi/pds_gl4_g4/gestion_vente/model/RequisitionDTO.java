package bi.pds_gl4_g4.gestion_vente.model;

import java.time.OffsetDateTime;

import jakarta.validation.constraints.NotNull;
import com.fasterxml.jackson.annotation.JsonProperty;

public class RequisitionDTO {

    private Integer id;

    @NotNull
    private Integer quantite;

    @NotNull
    private OffsetDateTime date;

    @NotNull
    private Integer stock;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Integer utilisateur;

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

    public OffsetDateTime getDate() {
        return date;
    }

    public void setDate(final OffsetDateTime date) {
        this.date = date;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(final Integer stock) {
        this.stock = stock;
    }

    public Integer getUtilisateur() {
        return utilisateur;
    }

    public void setUtilisateur(final Integer utilisateur) {
        this.utilisateur = utilisateur;
    }

}
