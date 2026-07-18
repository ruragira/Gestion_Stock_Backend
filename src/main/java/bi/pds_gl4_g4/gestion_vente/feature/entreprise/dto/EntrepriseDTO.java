package bi.pds_gl4_g4.gestion_vente.feature.entreprise.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;


public class EntrepriseDTO {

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

    @NotNull
    @Size(max = 20)
    private String nif;

    @NotNull
    @Size(max = 20)
    private String rc;

    @NotNull
    private Boolean assujettieTva;

    @Size(max = 100)
    private String logo;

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

    public Boolean getAssujettieTva() {
        return assujettieTva;
    }

    public void setAssujettieTva(final Boolean assujettieTva) {
        this.assujettieTva = assujettieTva;
    }

    public String getLogo() {
        return logo;
    }

    public void setLogo(final String logo) {
        this.logo = logo;
    }

}
