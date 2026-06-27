package bi.pds_gl4_g4.gestion_vente.events;


public class BeforeDeleteCommande {

    private Integer id;

    public BeforeDeleteCommande(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

}
