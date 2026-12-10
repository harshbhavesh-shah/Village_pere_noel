package batiments;

import _systeme.Couleur;
import personnages.Personnage;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class TourHorloge extends Batiment{

    /**
     * Construit la tour de l'horloge, qui n'accueille personne.
     *
     * @param area la superficie du bâtiment
     */
    public TourHorloge(int area) {
        super(area, 0, Proprete.bon);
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
    public void analyze(List<Batiment> buildings){
        System.out.println(String.format(Couleur.ANSI_CYAN + "Quantité de magie : %d - Heure : %tT" + Couleur.ANSI_RESET, countMagic(buildings) , LocalTime.now()));
    }

    /**
     * Renvoie la somme de la magie de chacun des personnages du village
     *
     * @param buildings la liste des bâtiments
     * @return (int) la quantite de magie
     */
    public int countMagic(List<Batiment> buildings) {
        int totalMagic = 0;
        for (Batiment b : buildings) {
            for (Personnage p : b.getCharacters()) {
                totalMagic += p.getMagic();
            }
        }
        return totalMagic;
    }
}
