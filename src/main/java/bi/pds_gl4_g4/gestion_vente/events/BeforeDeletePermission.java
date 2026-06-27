package bi.pds_gl4_g4.gestion_vente.events;


public class BeforeDeletePermission {

    private Integer id;

    public BeforeDeletePermission(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

}
