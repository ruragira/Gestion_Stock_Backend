package bi.pds_gl4_g4.gestion_vente.feature.paiment.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import bi.pds_gl4_g4.gestion_vente.feature.paiment.entity.Paiement;


public interface PaiementRepository extends JpaRepository<Paiement, Integer> {

    Paiement findFirstByCommandeId(Integer id);

}
