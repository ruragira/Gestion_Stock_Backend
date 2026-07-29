package bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.entity;

import java.util.HashSet;
import java.util.Set;

import bi.pds_gl4_g4.gestion_vente.domain.Requisition;
import bi.pds_gl4_g4.gestion_vente.feature.commande.entity.Commande;
import bi.pds_gl4_g4.gestion_vente.feature.produits.entity.Produit;
import bi.pds_gl4_g4.gestion_vente.feature.stock.entity.Stock;
import bi.pds_gl4_g4.gestion_vente.feature.utilisateurgroupe.entity.UtilisateurGroupes;
import bi.pds_gl4_g4.gestion_vente.feature.utilisateurpermission.entity.UtilisateurPermissions;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Utilisateur {

    @Id
    @Column(nullable = false, updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 100)
    private String nom;

    @Column(nullable = false, length = 100)
    private String prenom;

    @Column(nullable = false, length = 100)
    private String username;

    @Column(nullable = false, length = 15)
    private String telephone;

    @Column(nullable = false, length = 100)
    private String motDePasse;

    @Builder.Default
    @Column(nullable = false)
    private boolean enabled = true;

    @OneToMany(mappedBy = "utilisateur",fetch = FetchType.EAGER)
    private Set<UtilisateurGroupes> utilisateurUtilisateurGroupeses = new HashSet<>();

    @OneToMany(mappedBy = "utilisateur",fetch = FetchType.EAGER)
    private Set<UtilisateurPermissions> utilisateurUtilisateurPermissionses = new HashSet<>();

    @OneToMany(mappedBy = "utilisateur")
    private Set<Produit> utilisateurProduits = new HashSet<>();

    @OneToMany(mappedBy = "utilisateur")
    private Set<Stock> utilisateurStocks = new HashSet<>();

    @OneToMany(mappedBy = "utilisateur")
    private Set<Requisition> utilisateurRequisitions = new HashSet<>();

    @OneToMany(mappedBy = "utilisateur")
    private Set<Commande> utilisateurCommandes = new HashSet<>();

}
