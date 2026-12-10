package batiments;

import _systeme.Color;
import personnages.Personnage;

import java.time.LocalTime;
import java.util.List;

public class ClockTower extends Building {

    /**
     * Construit la tour de l'horloge, qui n'accueille personne.
     *
     * @param area la superficie du bâtiment
     */
    public ClockTower(int area) {
        super(area, 0, Cleanliness.bon);
    }

    /**
     * Ne fait rien : la tour de l'horloge n'a pas d'activité.
     */
    @Override
    public void runActivities() {

    }

    /**
     * Affiche dans le terminal la quantité de magie du village, ainsi que l'heure
     */
    public void analyze(List<Building> buildings){
        System.out.println(String.format(Color.ANSI_CYAN + "Quantité de magie : %d - Heure : %tT" + Color.ANSI_RESET, countMagic(buildings) , LocalTime.now()));
    }

    /**
     * Renvoie la somme de la magie de chacun des personnages du village
     *
     * @param buildings la liste des bâtiments
     * @return (int) la quantite de magie
     */
    public int countMagic(List<Building> buildings) {
        int totalMagic = 0;
        for (Building b : buildings) {
            for (Personnage p : b.getCharacters()) {
                totalMagic += p.getMagic();
            }
        }
        return totalMagic;
    }
}
