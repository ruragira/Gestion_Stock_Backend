package bi.pds_gl4_g4.gestion_vente.feature.paiment.repository;

import bi.pds_gl4_g4.gestion_vente.feature.paiment.entity.Paiement;
import org.springframework.data.jpa.repository.JpaRepository;


public interface PaiementRepository extends JpaRepository<Paiement, Integer> {

    Paiement findFirstByCommandeId(Integer id);

}
