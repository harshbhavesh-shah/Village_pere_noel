package batiments;

import _systeme.Couleur;
import personnages.Personnage;

public class Enclos extends Batiment{

    /**
     * Construit un enclos réservé à un seul type de personnage.
     *
     * @param area la superficie du bâtiment
     * @param capacity le nombre maximal de personnages accueillis
     * @param type le type de personnage admis
     */
     public Enclos(int area, int capacity, Class<? extends Personnage> type) {
        super(area, capacity, Proprete.bon);
        this.setAllowedTypes(new Class[]{type});
    }

    /**
     * Fait se reposer tous les occupants.
     */
    @Override
    public void runActivities() {
        for (Personnage character : getCharacters()) {
            character.rest();
        }
    }

    @Override
    public String toString(){
        return Couleur.ANSI_YELLOW + this.getClass().getSimpleName() + " (" + this.allowedTypes[0].getSimpleName() + ") " + Couleur.ANSI_WHITE + " (" + this.id + ")" + Couleur.ANSI_RESET;
    }
}
