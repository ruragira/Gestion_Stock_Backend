package bi.pds_gl4_g4.gestion_vente.feature.utilisateurgroupe.dto;

import bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.dto.UtilisateurDTO;
import bi.pds_gl4_g4.gestion_vente.feature.groupe.dto.GroupeDTO;

import jakarta.validation.constraints.NotNull;
import com.fasterxml.jackson.annotation.JsonProperty;

public class UtilisateurGroupesDTO {

    private Integer id;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private UtilisateurDTO utilisateur;

    @NotNull
    private GroupeDTO groupe;

    public Integer getId() {
        return id;
    }

    public void setId(final Integer id) {
        this.id = id;
    }

    public UtilisateurDTO getUtilisateur() {
        return utilisateur;
    }

    public void setUtilisateur(final UtilisateurDTO utilisateur) {
        this.utilisateur = utilisateur;
    }

    public GroupeDTO getGroupe() {
        return groupe;
    }

    public void setGroupe(final GroupeDTO groupe) {
        this.groupe = groupe;
    }

}
