package bi.pds_gl4_g4.gestion_vente.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;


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

    @OneToMany(mappedBy = "utilisateur")
    private Set<UtilisateurGroupes> utilisateurUtilisateurGroupeses = new HashSet<>();

    @OneToMany(mappedBy = "utilisateur")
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
