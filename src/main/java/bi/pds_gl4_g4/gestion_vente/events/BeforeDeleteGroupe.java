package bi.pds_gl4_g4.gestion_vente.events;


public class BeforeDeleteGroupe {

    private Integer id;

    public BeforeDeleteGroupe(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

}
