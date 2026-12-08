package batiments;

public class TourHorloge extends Batiment{

    /**
     * Construit la tour de l'horloge, qui n'accueille personne.
     *
     * @param superficie la superficie du bâtiment
     */
    public TourHorloge(int superficie) {
        super(superficie, 0, Proprete.bon);
    }

    /**
     * Ne fait rien : la tour de l'horloge n'a pas d'activité.
     */
    @Override
    public void executerActivites() {

    }
}
