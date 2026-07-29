package bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonIgnoreType;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonIncludeProperties;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;


@JsonInclude(content = Include.NON_NULL)
public class UtilisateurDTO {

    private Integer id;

    @NotNull
    @Size(max = 100)
    private String nom;

    @NotNull
    @Size(max = 100)
    private String prenom;

    @NotNull
    @Size(max = 100)
    private String username;

    @NotNull
    @Size(max = 15)
    private String telephone;

    @NotNull
    @Size(max = 100)
    private String motDePasse;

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

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(final String prenom) {
        this.prenom = prenom;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(final String username) {
        this.username = username;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(final String telephone) {
        this.telephone = telephone;
    }

    public String getMotDePasse() {
        return motDePasse;
    }

    public void setMotDePasse(final String motDePasse) {
        this.motDePasse = motDePasse;
    }
public UtilisateurDTO (String nom){this.nom=nom;}
public UtilisateurDTO (){}
}
