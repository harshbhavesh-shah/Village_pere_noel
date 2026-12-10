package batiments;

import personnages.EtreFantastique;
import personnages.Personnage;
import personnages.PeutSeDivertir;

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
        for (Personnage character : getCharacters()){
            if (character instanceof PeutSeDivertir funCharacter){
                funCharacter.haveFun();
            }
            if (character instanceof EtreFantastique fantasticCharacter){
                fantasticCharacter.beFantastic();
            }
        }
    }
}
