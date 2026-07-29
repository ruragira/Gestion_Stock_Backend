package bi.pds_gl4_g4.gestion_vente.feature.paiment.dto;

import bi.pds_gl4_g4.gestion_vente.feature.commande.dto.CommandeDTO;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;


public class PaiementDTO {

    private Integer id;

    @NotNull
    private OffsetDateTime datePaiement;

    @NotNull
    @Digits(integer = 10, fraction = 2)
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    @Schema(type = "string", example = "95.08")
    private BigDecimal montant;

    @NotNull
    private CommandeDTO commande;

    public Integer getId() {
        return id;
    }

    public void setId(final Integer id) {
        this.id = id;
    }

    public OffsetDateTime getDatePaiement() {
        return datePaiement;
    }

    public void setDatePaiement(final OffsetDateTime datePaiement) {
        this.datePaiement = datePaiement;
    }

    public BigDecimal getMontant() {
        return montant;
    }

    public void setMontant(final BigDecimal montant) {
        this.montant = montant;
    }

    public CommandeDTO getCommande() {
        return commande;
    }

    public void setCommande(final CommandeDTO commande) {
        this.commande = commande;
    }

}
