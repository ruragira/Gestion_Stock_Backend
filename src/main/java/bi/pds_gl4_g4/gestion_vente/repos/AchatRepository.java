package bi.pds_gl4_g4.gestion_vente.repos;

import bi.pds_gl4_g4.gestion_vente.domain.Achat;
import org.springframework.data.jpa.repository.JpaRepository;


public interface AchatRepository extends JpaRepository<Achat, Integer> {

    Achat findFirstByProduitId(Integer id);

    Achat findFirstByFournisseurId(Integer id);

}
