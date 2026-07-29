package bi.pds_gl4_g4.gestion_vente.feature.fournisseur.entity;

import java.util.HashSet;
import java.util.Set;

import bi.pds_gl4_g4.gestion_vente.feature.achat.entity.Achat;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;


@Entity
public class Fournisseur {

    @Id
    @Column(nullable = false, updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 100)
    private String nom;

    @Column(nullable = false, length = 200)
    private String adresse;

    @Column(nullable = false, length = 15)
    private String telephone;

    @Column(length = 20)
    private String nif;

    @Column(length = 20)
    private String rc;

    @OneToMany(mappedBy = "fournisseur")
    private Set<Achat> fournisseurAchats = new HashSet<>();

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

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(final String adresse) {
        this.adresse = adresse;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(final String telephone) {
        this.telephone = telephone;
    }

    public String getNif() {
        return nif;
    }

    public void setNif(final String nif) {
        this.nif = nif;
    }

    public String getRc() {
        return rc;
    }

    public void setRc(final String rc) {
        this.rc = rc;
    }

    public Set<Achat> getFournisseurAchats() {
        return fournisseurAchats;
    }

    public void setFournisseurAchats(final Set<Achat> fournisseurAchats) {
        this.fournisseurAchats = fournisseurAchats;
    }

}
