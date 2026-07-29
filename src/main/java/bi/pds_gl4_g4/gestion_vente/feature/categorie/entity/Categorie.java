package bi.pds_gl4_g4.gestion_vente.feature.categorie.entity;

import java.util.HashSet;
import java.util.Set;

import bi.pds_gl4_g4.gestion_vente.feature.produits.entity.Produit;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;


@Entity
public class Categorie {

    @Id
    @Column(nullable = false, updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 100)
    private String nom;

    @Column(columnDefinition = "longtext", name = "\"description\"")
    private String description;

    @OneToMany(mappedBy = "categorie")
    private Set<Produit> categorieProduits = new HashSet<>();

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

    public Set<Produit> getCategorieProduits() {
        return categorieProduits;
    }

    public void setCategorieProduits(final Set<Produit> categorieProduits) {
        this.categorieProduits = categorieProduits;
    }

}
