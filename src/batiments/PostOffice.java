package batiments;

import personnages.*;

public class PostOffice extends Building {
    /**
     * Construit un bureau de poste, de catégorie humanoïde.
     *
     * @param area la superficie du bâtiment
     * @param capacity le nombre maximal de personnages accueillis
     */
    public PostOffice(int area, int capacity) {
        super(area, capacity, Cleanliness.bon);
        setAllowedCategory(Humanoide.class);
    }

    /**
     * Fait travailler les elfes présents.
     */
    @Override
    public void runActivities() {
        for (Personnage character : getCharacters()) {
            if (character instanceof PeutTravailler workingCharacter) {
                if (workingCharacter instanceof Elfe) {
                    workingCharacter.work();
                }
            }
        }
    }
}
