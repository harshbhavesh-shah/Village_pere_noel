package batiments;

import personnages.*;

public class Workshop extends Building {

    /**
     * Construit un atelier, de catégorie humanoïde.
     *
     * @param area la superficie du bâtiment
     * @param capacity le nombre maximal de personnages accueillis
     */
    public Workshop(int area, int capacity) {
        super(area, capacity, Cleanliness.bon);
        setAllowedCategory(Humanoide.class);
    }

    /**
     * Fait travailler les lutins et les fées présents.
     */
    @Override
    public void runActivities() {
        for (Personnage character : getCharacters()) {
            if (character instanceof PeutTravailler workingCharacter) {
                if (workingCharacter instanceof Lutin || workingCharacter instanceof Fee) {
                    workingCharacter.work();
                }
            }
        }
    }
}
