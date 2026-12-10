package batiments;

import personnages.Humanoid;
import personnages.Character;
import personnages.Entertainable;

public class Shop extends Building {
    /**
     * Construit une boutique, de catégorie humanoïde.
     *
     * @param area la superficie du bâtiment
     * @param capacity le nombre maximal de personnages accueillis
     */
    public Shop(int area, int capacity) {
        super(area, capacity, Cleanliness.bon);
        setAllowedCategory(Humanoid.class);
    }

    /**
     * Fait se divertir les occupants qui le peuvent.
     */
    @Override
    public void runActivities() {
        for (Character character : getCharacters()) {
            if (character instanceof Entertainable funCharacter) {
                funCharacter.haveFun();
            }
        }
    }
}
