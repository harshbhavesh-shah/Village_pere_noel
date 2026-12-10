package batiments;

import personnages.EtreFantastique;
import personnages.Personnage;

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
        for (Personnage character : getCharacters()) {
            if (character instanceof EtreFantastique fantasticCharacter) {
                fantasticCharacter.beFantastic();
            }
        }
    }
}
