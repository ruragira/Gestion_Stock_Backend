package bi.pds_gl4_g4.gestion_vente.repos;

import bi.pds_gl4_g4.gestion_vente.domain.Vente;
import org.springframework.data.jpa.repository.JpaRepository;


public interface VenteRepository extends JpaRepository<Vente, Integer> {

    Vente findFirstByProduitId(Integer id);

    Vente findFirstByCommandeId(Integer id);

}
