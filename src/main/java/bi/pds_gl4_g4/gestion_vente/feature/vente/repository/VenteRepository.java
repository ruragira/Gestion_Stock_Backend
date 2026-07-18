package bi.pds_gl4_g4.gestion_vente.feature.vente.repository;

import bi.pds_gl4_g4.gestion_vente.feature.vente.entity.Vente;
import org.springframework.data.jpa.repository.JpaRepository;


public interface VenteRepository extends JpaRepository<Vente, Integer> {

    Vente findFirstByProduitId(Integer id);

    Vente findFirstByCommandeId(Integer id);

}
