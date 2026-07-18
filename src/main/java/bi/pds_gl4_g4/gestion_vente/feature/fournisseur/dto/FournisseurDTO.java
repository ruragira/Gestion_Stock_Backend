package bi.pds_gl4_g4.gestion_vente.feature.fournisseur.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;


public class FournisseurDTO {

    private Integer id;

    @NotNull
    @Size(max = 100)
    private String nom;

    @NotNull
    @Size(max = 200)
    private String adresse;

    @NotNull
    @Size(max = 15)
    private String telephone;

    @Size(max = 20)
    private String nif;

    @Size(max = 20)
    private String rc;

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

}
