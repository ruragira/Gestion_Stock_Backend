package bi.pds_gl4_g4.gestion_vente.feature.vente.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import bi.pds_gl4_g4.gestion_vente.feature.vente.entity.Vente;


public interface VenteRepository extends JpaRepository<Vente, Integer> {

    Vente findFirstByProduitId(Integer id);

    Vente findFirstByCommandeId(Integer id);

}
