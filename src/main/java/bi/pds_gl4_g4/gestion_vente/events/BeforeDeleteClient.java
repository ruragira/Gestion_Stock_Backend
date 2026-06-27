package bi.pds_gl4_g4.gestion_vente.events;


public class BeforeDeleteClient {

    private Integer id;

    public BeforeDeleteClient(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

}
