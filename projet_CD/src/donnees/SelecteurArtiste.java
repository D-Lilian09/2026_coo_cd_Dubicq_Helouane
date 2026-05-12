package donnees;

public class SelecteurArtiste implements Selecteur {

    private String nomArtiste;

    public SelecteurArtiste(String nomArtiste) {
        this.nomArtiste = nomArtiste;
    }

    public boolean garderCd(CD cd) {
        return cd.getNomArtiste().equalsIgnoreCase(this.nomArtiste);
    }
}