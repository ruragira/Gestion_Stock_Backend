package bi.pds_gl4_g4.gestion_vente.feature.produits.entity;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

import bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.entity.Utilisateur;
import bi.pds_gl4_g4.gestion_vente.feature.achat.entity.Achat;
import bi.pds_gl4_g4.gestion_vente.feature.categorie.entity.Categorie;
import bi.pds_gl4_g4.gestion_vente.feature.stock.entity.Stock;
import bi.pds_gl4_g4.gestion_vente.feature.vente.entity.Vente;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Data;


@Data
@Entity
public class Produit {

    @Id
    @Column(nullable = false, updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 100)
    private String nom;

    @Column(length = 255)
    private String icon;

    @Column(columnDefinition = "longtext", name = "\"description\"")
    private String description;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal prixUnitaire;

    @Column(nullable = false)
    private Integer quantite = 0;

    @Column(nullable = false)
    private Integer delais;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "categorie_id", nullable = false)
    private Categorie categorie;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "utilisateur_id", nullable = false)
    private Utilisateur utilisateur;

    @OneToMany(mappedBy = "produit")
    private Set<Stock> produitStocks = new HashSet<>();

    @OneToMany(mappedBy = "produit")
    private Set<Achat> produitAchats = new HashSet<>();

    @OneToMany(mappedBy = "produit")
    private Set<Vente> produitVentes = new HashSet<>();
}
