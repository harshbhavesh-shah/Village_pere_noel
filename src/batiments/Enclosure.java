package batiments;

import _systeme.Color;
import personnages.Personnage;

public class Enclosure extends Building {

    /**
     * Construit un enclos réservé à un seul type de personnage.
     *
     * @param area la superficie du bâtiment
     * @param capacity le nombre maximal de personnages accueillis
     * @param type le type de personnage admis
     */
     public Enclosure(int area, int capacity, Class<? extends Personnage> type) {
        super(area, capacity, Cleanliness.bon);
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
        return Color.ANSI_YELLOW + this.getClass().getSimpleName() + " (" + this.allowedTypes[0].getSimpleName() + ") " + Color.ANSI_WHITE + " (" + this.id + ")" + Color.ANSI_RESET;
    }
}
