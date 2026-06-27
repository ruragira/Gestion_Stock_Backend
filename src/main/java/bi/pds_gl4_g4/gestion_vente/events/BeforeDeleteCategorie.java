package bi.pds_gl4_g4.gestion_vente.events;


public class BeforeDeleteCategorie {

    private Integer id;

    public BeforeDeleteCategorie(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

}
