package bi.pds_gl4_g4.gestion_vente.feature.commande.dto;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import com.fasterxml.jackson.annotation.JsonProperty;

public class CommandeDTO {

    private Integer id;

    @NotNull
    private OffsetDateTime date;

    @NotNull
    @Digits(integer = 10, fraction = 2)
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    @Schema(type = "string", example = "32.08")
    private BigDecimal total;

    @NotNull
    @Digits(integer = 10, fraction = 2)
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    @Schema(type = "string", example = "75.08")
    private BigDecimal totalPaye;

    @NotNull
    private Integer client;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Integer utilisateur;

    public Integer getId() {
        return id;
    }

    public void setId(final Integer id) {
        this.id = id;
    }

    public OffsetDateTime getDate() {
        return date;
    }

    public void setDate(final OffsetDateTime date) {
        this.date = date;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(final BigDecimal total) {
        this.total = total;
    }

    public BigDecimal getTotalPaye() {
        return totalPaye;
    }

    public void setTotalPaye(final BigDecimal totalPaye) {
        this.totalPaye = totalPaye;
    }

    public Integer getClient() {
        return client;
    }

    public void setClient(final Integer client) {
        this.client = client;
    }

    public Integer getUtilisateur() {
        return utilisateur;
    }

    public void setUtilisateur(final Integer utilisateur) {
        this.utilisateur = utilisateur;
    }

}
