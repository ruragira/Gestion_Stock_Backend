package bi.pds_gl4_g4.gestion_vente.events;


public class BeforeDeleteStock {

    private Integer id;

    public BeforeDeleteStock(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

}
