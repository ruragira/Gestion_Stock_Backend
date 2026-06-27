package bi.pds_gl4_g4.gestion_vente.events;


public class BeforeDeleteFournisseur {

    private Integer id;

    public BeforeDeleteFournisseur(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

}
