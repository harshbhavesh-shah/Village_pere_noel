package batiments;

import personnages.*;

public class BureauDePoste extends Batiment{
    /**
     * Construit un bureau de poste, de catégorie humanoïde.
     *
     * @param area la superficie du bâtiment
     * @param capacity le nombre maximal de personnages accueillis
     */
    public BureauDePoste(int area, int capacity) {
        super(area, capacity, Proprete.bon);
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
