package bi.pds_gl4_g4.gestion_vente.feature.fournisseur.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import bi.pds_gl4_g4.gestion_vente.feature.fournisseur.entity.Fournisseur;


public interface FournisseurRepository extends JpaRepository<Fournisseur, Integer> {
}
