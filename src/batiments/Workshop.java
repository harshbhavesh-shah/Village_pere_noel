package batiments;

import personnages.*;
import personnages.Character;

public class Workshop extends Building {

    /**
     * Construit un atelier, de catégorie humanoïde.
     *
     * @param area la superficie du bâtiment
     * @param capacity le nombre maximal de personnages accueillis
     */
    public Workshop(int area, int capacity) {
        super(area, capacity, Cleanliness.bon);
        setAllowedCategory(Humanoid.class);
    }

    /**
     * Fait travailler les lutins et les fées présents.
     */
    @Override
    public void runActivities() {
        for (Character character : getCharacters()) {
            if (character instanceof Worker workingCharacter) {
                if (workingCharacter instanceof Imp || workingCharacter instanceof Fairy) {
                    workingCharacter.work();
                }
            }
        }
    }
}
