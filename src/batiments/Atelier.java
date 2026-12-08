package batiments;

import personnages.*;

public class Atelier extends Batiment{

    /**
     * Construit un atelier, réservé aux lutins et aux fées.
     *
     * @param superficie la superficie du bâtiment
     * @param capacite le nombre maximal de personnages accueillis
     */
    public Atelier(int superficie, int capacite) {
        super(superficie, capacite, Proprete.bon);
        setCategorieAutorise(Humanoide.class);
        setTypesAutorise(new Class[]{Lutin.class, Fee.class});
    }

    /**
     * Fait travailler les lutins et les fées présents.
     */
    @Override
    public void executerActivites() {
        for (Personnage personnage : getPersonnages()) {
            if (personnage instanceof Travailler persoTravailleur) {
                if (persoTravailleur instanceof Lutin || persoTravailleur instanceof Fee) {
                    persoTravailleur.travailler();
                }
            }
        }
    }
}
