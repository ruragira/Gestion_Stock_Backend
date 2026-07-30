package bi.pds_gl4_g4.gestion_vente.feature.stock.dto;

import java.time.LocalDate;
import java.time.OffsetDateTime;

import jakarta.validation.constraints.NotNull;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class InStockDTO {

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
}
