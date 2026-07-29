package bi.pds_gl4_g4.gestion_vente.feature.commande.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import bi.pds_gl4_g4.gestion_vente.feature.commande.entity.Commande;


public interface CommandeRepository extends JpaRepository<Commande, Integer> {

    Commande findFirstByClientId(Integer id);

    Commande findFirstByUtilisateurId(Integer id);

}
