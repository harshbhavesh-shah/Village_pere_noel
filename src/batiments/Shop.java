package batiments;

import personnages.Humanoide;
import personnages.Personnage;
import personnages.PeutSeDivertir;

public class Shop extends Building {
    /**
     * Construit une boutique, de catégorie humanoïde.
     *
     * @param area la superficie du bâtiment
     * @param capacity le nombre maximal de personnages accueillis
     */
    public Shop(int area, int capacity) {
        super(area, capacity, Cleanliness.bon);
        setAllowedCategory(Humanoide.class);
    }

    /**
     * Fait se divertir les occupants qui le peuvent.
     */
    @Override
    public void runActivities() {
        for (Personnage character : getCharacters()) {
            if (character instanceof PeutSeDivertir funCharacter) {
                funCharacter.haveFun();
            }
        }
    }
}
