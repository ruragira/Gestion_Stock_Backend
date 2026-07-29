package bi.pds_gl4_g4.gestion_vente.feature.client.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import bi.pds_gl4_g4.gestion_vente.feature.client.entity.Client;


public interface ClientRepository extends JpaRepository<Client, Integer> {
}
