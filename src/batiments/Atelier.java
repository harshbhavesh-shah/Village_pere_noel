package batiments;

import personnages.*;

public class Atelier extends Batiment{

    /**
     * Construit un atelier, de catégorie humanoïde.
     *
     * @param area la superficie du bâtiment
     * @param capacity le nombre maximal de personnages accueillis
     */
    public Atelier(int area, int capacity) {
        super(area, capacity, Proprete.bon);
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
