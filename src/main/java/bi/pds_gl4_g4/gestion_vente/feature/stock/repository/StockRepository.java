package bi.pds_gl4_g4.gestion_vente.feature.stock.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import bi.pds_gl4_g4.gestion_vente.feature.stock.entity.Stock;


public interface StockRepository extends JpaRepository<Stock, Integer> {

    Stock findFirstByProduitId(Integer id);

    Stock findFirstByUtilisateurId(Integer id);

}
