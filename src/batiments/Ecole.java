package batiments;

import personnages.EtreFantastique;
import personnages.Personnage;
import personnages.Travailler;

public class Ecole extends Batiment{
    /**
     * Construit une école.
     *
     * @param superficie la superficie du bâtiment
     * @param capacite le nombre maximal de personnages accueillis
     */
    public Ecole(int superficie, int capacite) {
        super(superficie, capacite, Proprete.bon);
    }

    /**
     * Fait agir les êtres fantastiques présents.
     */
    @Override
    public void executerActivites() {
        for (Personnage personnage : getPersonnages()) {
            if (personnage instanceof EtreFantastique persoFantastique) {
                persoFantastique.etreFantastique();
            }
        }
    }
}
