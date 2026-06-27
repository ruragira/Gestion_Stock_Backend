package bi.pds_gl4_g4.gestion_vente.repos;

import bi.pds_gl4_g4.gestion_vente.domain.Requisition;
import org.springframework.data.jpa.repository.JpaRepository;


public interface RequisitionRepository extends JpaRepository<Requisition, Integer> {

    Requisition findFirstByStockId(Integer id);

    Requisition findFirstByUtilisateurId(Integer id);

}
