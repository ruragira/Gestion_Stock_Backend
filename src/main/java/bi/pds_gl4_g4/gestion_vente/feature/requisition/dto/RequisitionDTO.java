package bi.pds_gl4_g4.gestion_vente.feature.requisition.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.OffsetDateTime;

@Data
public class RequisitionDTO {

    private Integer id;

    @NotNull
    private Integer quantite;

    @NotNull
    private OffsetDateTime date=OffsetDateTime.now();

    @NotNull
    private Integer stock;


}
