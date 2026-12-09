package batiments;

import personnages.*;

public class BureauDePoste extends Batiment{
    /**
     * Construit un bureau de poste, de catégorie humanoïde.
     *
     * @param superficie la superficie du bâtiment
     * @param capacite le nombre maximal de personnages accueillis
     */
    public BureauDePoste(int superficie, int capacite) {
        super(superficie, capacite, Proprete.bon);
        setCategorieAutorise(Humanoide.class);
    }

    /**
     * Fait travailler les elfes présents.
     */
    @Override
    public void executerActivites() {
        for (Personnage personnage : getPersonnages()) {
            if (personnage instanceof PeutTravailler persoTravailleur) {
                if (persoTravailleur instanceof Elfe) {
                    persoTravailleur.travailler();
                }
            }
        }
    }
}
