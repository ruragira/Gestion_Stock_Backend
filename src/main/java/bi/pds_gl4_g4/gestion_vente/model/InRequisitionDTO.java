package bi.pds_gl4_g4.gestion_vente.model;

import bi.pds_gl4_g4.gestion_vente.feature.stock.dto.StockDTO;
import bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.dto.UtilisateurDTO;

import java.time.OffsetDateTime;

import jakarta.validation.constraints.NotNull;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class InRequisitionDTO {

    private Integer id;

    @NotNull
    private Integer quantite;

    private OffsetDateTime date = OffsetDateTime.now();

    @NotNull
    private Integer stock;

}
