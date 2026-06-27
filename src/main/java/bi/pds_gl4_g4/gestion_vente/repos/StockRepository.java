package bi.pds_gl4_g4.gestion_vente.repos;

import bi.pds_gl4_g4.gestion_vente.domain.Stock;
import org.springframework.data.jpa.repository.JpaRepository;


public interface StockRepository extends JpaRepository<Stock, Integer> {

    Stock findFirstByProduitId(Integer id);

    Stock findFirstByUtilisateurId(Integer id);

}
