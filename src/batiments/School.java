package batiments;

import personnages.isFantastic;
import personnages.Character;

public class School extends Building {
    /**
     * Construit une école.
     *
     * @param area la superficie du bâtiment
     * @param capacity le nombre maximal de personnages accueillis
     */
    public School(int area, int capacity) {
        super(area, capacity, Cleanliness.bon);
    }

    /**
     * Fait agir les êtres fantastiques présents.
     */
    @Override
    public void runActivities() {
        for (Character character : getCharacters()) {
            if (character instanceof isFantastic fantasticCharacter) {
                fantasticCharacter.beFantastic();
            }
        }
    }
}
