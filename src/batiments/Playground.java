package batiments;

import personnages.isFantastic;
import personnages.Character;
import personnages.Entertainable;

public class Playground extends Building {
    /**
     * Construit une aire de jeu.
     *
     * @param area la superficie du bâtiment
     * @param capacity le nombre maximal de personnages accueillis
     */
    public Playground(int area, int capacity) {
        super(area, capacity, Cleanliness.bon);
    }

    /**
     * Fait se divertir les occupants qui le peuvent et agir les êtres fantastiques.
     */
    @Override
    public void runActivities() {
        for (Character character : getCharacters()){
            if (character instanceof Entertainable funCharacter){
                funCharacter.haveFun();
            }
            if (character instanceof isFantastic fantasticCharacter){
                fantasticCharacter.beFantastic();
            }
        }
    }
}
