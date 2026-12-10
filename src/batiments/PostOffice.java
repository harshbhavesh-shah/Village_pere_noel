package batiments;

import personnages.*;
import personnages.Character;

public class PostOffice extends Building {
    /**
     * Construit un bureau de poste, de catégorie humanoïde.
     *
     * @param area la superficie du bâtiment
     * @param capacity le nombre maximal de personnages accueillis
     */
    public PostOffice(int area, int capacity) {
        super(area, capacity, Cleanliness.bon);
        setAllowedCategory(Humanoid.class);
    }

    /**
     * Fait travailler les elfes présents.
     */
    @Override
    public void runActivities() {
        for (Character character : getCharacters()) {
            if (character instanceof Worker workingCharacter) {
                if (workingCharacter instanceof Elf) {
                    workingCharacter.work();
                }
            }
        }
    }
}
