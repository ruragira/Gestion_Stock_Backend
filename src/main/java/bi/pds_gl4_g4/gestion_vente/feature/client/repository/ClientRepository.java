package bi.pds_gl4_g4.gestion_vente.feature.client.repository;

import bi.pds_gl4_g4.gestion_vente.feature.client.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ClientRepository extends JpaRepository<Client, Integer> {
}
