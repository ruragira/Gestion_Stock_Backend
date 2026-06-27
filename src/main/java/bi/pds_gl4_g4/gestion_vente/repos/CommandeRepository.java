package bi.pds_gl4_g4.gestion_vente.repos;

import bi.pds_gl4_g4.gestion_vente.domain.Commande;
import org.springframework.data.jpa.repository.JpaRepository;


public interface CommandeRepository extends JpaRepository<Commande, Integer> {

    Commande findFirstByClientId(Integer id);

    Commande findFirstByUtilisateurId(Integer id);

}
