package bi.pds_gl4_g4.gestion_vente.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;


@Entity
public class Produit {

    @Id
    @Column(nullable = false, updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 100)
    private String nom;

    @Column(columnDefinition = "longtext", name = "\"description\"")
    private String description;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal prixUnitaire;

    @Column(nullable = false)
    private Integer quantite;

    @Column(nullable = false)
    private Integer delais;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "categorie_id", nullable = false)
    private Categorie categorie;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "utilisateur_id", nullable = false)
    private Utilisateur utilisateur;

    @OneToMany(mappedBy = "produit")
    private Set<Stock> produitStocks = new HashSet<>();

    @OneToMany(mappedBy = "produit")
    private Set<Achat> produitAchats = new HashSet<>();

    @OneToMany(mappedBy = "produit")
    private Set<Vente> produitVentes = new HashSet<>();

    public Integer getId() {
        return id;
    }

    public void setId(final Integer id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(final String nom) {
        this.nom = nom;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(final String description) {
        this.description = description;
    }

    public BigDecimal getPrixUnitaire() {
        return prixUnitaire;
    }

    public void setPrixUnitaire(final BigDecimal prixUnitaire) {
        this.prixUnitaire = prixUnitaire;
    }

    public Integer getQuantite() {
        return quantite;
    }

    public void setQuantite(final Integer quantite) {
        this.quantite = quantite;
    }

    public Integer getDelais() {
        return delais;
    }

    public void setDelais(final Integer delais) {
        this.delais = delais;
    }

    public Categorie getCategorie() {
        return categorie;
    }

    public void setCategorie(final Categorie categorie) {
        this.categorie = categorie;
    }

    public Utilisateur getUtilisateur() {
        return utilisateur;
    }

    public void setUtilisateur(final Utilisateur utilisateur) {
        this.utilisateur = utilisateur;
    }

    public Set<Stock> getProduitStocks() {
        return produitStocks;
    }

    public void setProduitStocks(final Set<Stock> produitStocks) {
        this.produitStocks = produitStocks;
    }

    public Set<Achat> getProduitAchats() {
        return produitAchats;
    }

    public void setProduitAchats(final Set<Achat> produitAchats) {
        this.produitAchats = produitAchats;
    }

    public Set<Vente> getProduitVentes() {
        return produitVentes;
    }

    public void setProduitVentes(final Set<Vente> produitVentes) {
        this.produitVentes = produitVentes;
    }

}
