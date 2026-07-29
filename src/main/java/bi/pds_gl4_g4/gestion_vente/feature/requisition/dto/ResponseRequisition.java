package bi.pds_gl4_g4.gestion_vente.feature.requisition.dto;

import java.time.OffsetDateTime;

import bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.dto.UtilisateurDTO;
import bi.pds_gl4_g4.gestion_vente.feature.stock.dto.StockDTO;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ResponseRequisition {
    private Integer id;
    private Integer quantite;
    private OffsetDateTime date;
    private StockDTO stock;
    private UtilisateurDTO utilisateur;
}
