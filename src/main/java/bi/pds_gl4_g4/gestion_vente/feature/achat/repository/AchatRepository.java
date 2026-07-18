package bi.pds_gl4_g4.gestion_vente.feature.achat.repository;

import bi.pds_gl4_g4.gestion_vente.feature.achat.entity.Achat;
import org.springframework.data.jpa.repository.JpaRepository;


public interface AchatRepository extends JpaRepository<Achat, Integer> {

    Achat findFirstByProduitId(Integer id);

    Achat findFirstByFournisseurId(Integer id);

}
