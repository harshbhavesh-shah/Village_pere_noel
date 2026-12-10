package batiments;

public class SantaHouse extends Building {

    /**
     * Construit la maison du Père Noël, qui n'accueille personne.
     *
     * @param area la superficie du bâtiment
     */
    public SantaHouse(int area) {
        super(area, 0, Cleanliness.bon);
    }

    /**
     * Ne fait rien : la maison du Père Noël n'a pas d'activité.
     */
    @Override
    public void runActivities() {

    }
}
