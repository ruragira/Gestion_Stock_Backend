package bi.pds_gl4_g4.gestion_vente.feature.stock.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;
import java.time.OffsetDateTime;

@Data
public class StockDTO {

    private Integer id;

    private Integer quantiteInitiale;

    @NotNull
    private Integer quantite;

    private LocalDate dateExpiration;

    @NotNull
    private Integer produit;

    public StockDTO(Integer quantiteInitiale, @NotNull Integer quantite, LocalDate dateExpiration) {
        this.quantiteInitiale = quantiteInitiale;
        this.quantite = quantite;
        this.dateExpiration = dateExpiration;
    }

    
}
