package bi.pds_gl4_g4.gestion_vente.feature.achat.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import bi.pds_gl4_g4.gestion_vente.feature.achat.entity.Achat;


public interface AchatRepository extends JpaRepository<Achat, Integer> {

    Achat findFirstByProduitId(Integer id);

    Achat findFirstByFournisseurId(Integer id);

}
