package batiments;

public class MaisonPN extends Batiment{

    /**
     * Construit la maison du Père Noël, qui n'accueille personne.
     *
     * @param area la superficie du bâtiment
     */
    public MaisonPN(int area) {
        super(area, 0, Proprete.bon);
    }

    /**
     * Ne fait rien : la maison du Père Noël n'a pas d'activité.
     */
    @Override
    public void runActivities() {

    }
}
