package bi.pds_gl4_g4.gestion_vente.feature.permission.entity;

import java.util.HashSet;
import java.util.Set;

import bi.pds_gl4_g4.gestion_vente.feature.groupepermission.entity.GroupePermissions;
import bi.pds_gl4_g4.gestion_vente.feature.utilisateurpermission.entity.UtilisateurPermissions;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;


@Entity
public class Permission {

    @Id
    @Column(nullable = false, updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 100)
    private String nom;

    @OneToMany(mappedBy = "permission")
    private Set<GroupePermissions> permissionGroupePermissionses = new HashSet<>();

    @OneToMany(mappedBy = "permission")
    private Set<UtilisateurPermissions> permissionUtilisateurPermissionses = new HashSet<>();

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

    public Set<GroupePermissions> getPermissionGroupePermissionses() {
        return permissionGroupePermissionses;
    }

    public void setPermissionGroupePermissionses(
            final Set<GroupePermissions> permissionGroupePermissionses) {
        this.permissionGroupePermissionses = permissionGroupePermissionses;
    }

    public Set<UtilisateurPermissions> getPermissionUtilisateurPermissionses() {
        return permissionUtilisateurPermissionses;
    }

    public void setPermissionUtilisateurPermissionses(
            final Set<UtilisateurPermissions> permissionUtilisateurPermissionses) {
        this.permissionUtilisateurPermissionses = permissionUtilisateurPermissionses;
    }

}
