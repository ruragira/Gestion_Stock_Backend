package bi.pds_gl4_g4.gestion_vente.feature.utilisateurgroupe.dto;

import jakarta.validation.constraints.NotNull;
import com.fasterxml.jackson.annotation.JsonProperty;

public class UtilisateurGroupesDTO {

    private Integer id;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Integer utilisateur;

    @NotNull
    private Integer groupe;

    public Integer getId() {
        return id;
    }

    public void setId(final Integer id) {
        this.id = id;
    }

    public Integer getUtilisateur() {
        return utilisateur;
    }

    public void setUtilisateur(final Integer utilisateur) {
        this.utilisateur = utilisateur;
    }

    public Integer getGroupe() {
        return groupe;
    }

    public void setGroupe(final Integer groupe) {
        this.groupe = groupe;
    }

}
