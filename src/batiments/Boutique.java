package batiments;

import personnages.Humanoide;
import personnages.Personnage;
import personnages.PeutSeDivertir;

public class Boutique extends Batiment{
    /**
     * Construit une boutique, de catégorie humanoïde.
     *
     * @param superficie la superficie du bâtiment
     * @param capacite le nombre maximal de personnages accueillis
     */
    public Boutique(int superficie, int capacite) {
        super(superficie, capacite, Proprete.bon);
        setCategorieAutorise(Humanoide.class);
    }

    /**
     * Fait se divertir les occupants qui le peuvent.
     */
    @Override
    public void executerActivites() {
        for (Personnage personnage : getPersonnages()) {
            if (personnage instanceof PeutSeDivertir persoDivertissable) {
                persoDivertissable.seDivertir();
            }
        }
    }
}
