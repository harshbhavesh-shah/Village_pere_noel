package batiments;

import personnages.*;

public class Atelier extends Batiment{

    /**
     * Construit un atelier, de catégorie humanoïde.
     *
     * @param superficie la superficie du bâtiment
     * @param capacite le nombre maximal de personnages accueillis
     */
    public Atelier(int superficie, int capacite) {
        super(superficie, capacite, Proprete.bon);
        setCategorieAutorise(Humanoide.class);
    }

    /**
     * Fait travailler les lutins et les fées présents.
     */
    @Override
    public void executerActivites() {
        for (Personnage personnage : getPersonnages()) {
            if (personnage instanceof PeutTravailler persoTravailleur) {
                if (persoTravailleur instanceof Lutin || persoTravailleur instanceof Fee) {
                    persoTravailleur.travailler();
                }
            }
        }
    }
}
