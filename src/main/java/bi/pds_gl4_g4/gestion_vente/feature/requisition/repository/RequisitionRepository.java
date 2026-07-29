package bi.pds_gl4_g4.gestion_vente.feature.requisition.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import bi.pds_gl4_g4.gestion_vente.feature.requisition.entity.domain.Requisition;


public interface RequisitionRepository extends JpaRepository<Requisition, Integer> {

    Requisition findFirstByStockId(Integer id);

    Requisition findFirstByUtilisateurId(Integer id);

}
