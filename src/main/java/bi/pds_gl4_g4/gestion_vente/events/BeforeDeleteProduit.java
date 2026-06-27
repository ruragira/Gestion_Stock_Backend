package bi.pds_gl4_g4.gestion_vente.events;


public class BeforeDeleteProduit {

    private Integer id;

    public BeforeDeleteProduit(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

}
