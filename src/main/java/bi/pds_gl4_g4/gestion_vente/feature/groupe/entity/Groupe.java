package bi.pds_gl4_g4.gestion_vente.feature.groupe.entity;

import java.util.HashSet;
import java.util.Set;

import bi.pds_gl4_g4.gestion_vente.feature.groupepermission.entity.GroupePermissions;
import bi.pds_gl4_g4.gestion_vente.feature.utilisateurgroupe.entity.UtilisateurGroupes;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;


@Entity
public class Groupe {

    @Id
    @Column(nullable = false, updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 100)
    private String nom;

    @OneToMany(mappedBy = "groupe")
    private Set<GroupePermissions> groupeGroupePermissionses = new HashSet<>();

    @OneToMany(mappedBy = "groupe")
    private Set<UtilisateurGroupes> groupeUtilisateurGroupeses = new HashSet<>();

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

    public Set<GroupePermissions> getGroupeGroupePermissionses() {
        return groupeGroupePermissionses;
    }

    public void setGroupeGroupePermissionses(
            final Set<GroupePermissions> groupeGroupePermissionses) {
        this.groupeGroupePermissionses = groupeGroupePermissionses;
    }

    public Set<UtilisateurGroupes> getGroupeUtilisateurGroupeses() {
        return groupeUtilisateurGroupeses;
    }

    public void setGroupeUtilisateurGroupeses(
            final Set<UtilisateurGroupes> groupeUtilisateurGroupeses) {
        this.groupeUtilisateurGroupeses = groupeUtilisateurGroupeses;
    }

}
