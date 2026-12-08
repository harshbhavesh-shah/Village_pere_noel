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

    public void analyser(List<Batiment> batiments){
        System.out.println(String.format(Couleur.ANSI_CYAN + "Quantité de magie : %d - Heure : %tT" + Couleur.ANSI_RESET, compterMagie(batiments) , LocalTime.now()));
    }

    public int compterMagie(List<Batiment> batiments) {
        int magieTotale = 0;
        for (Batiment b : batiments) {
            for (Personnage p : b.getPersonnages()) {
                magieTotale += p.getMagie();
            }
        }
        return magieTotale;
    }
}
