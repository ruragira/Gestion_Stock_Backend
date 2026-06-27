package bi.pds_gl4_g4.gestion_vente.events;


public class BeforeDeleteUtilisateur {

    private Integer id;

    public BeforeDeleteUtilisateur(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

}
