package batiments;

import _systeme.Couleur;
import personnages.Personnage;

public class Enclos extends Batiment{

    /**
     * Construit un enclos réservé à un seul type de personnage.
     *
     * @param superficie la superficie du bâtiment
     * @param capacite le nombre maximal de personnages accueillis
     * @param type le type de personnage admis
     */
     public Enclos(int superficie, int capacite, Class<? extends Personnage> type) {
        super(superficie, capacite, Proprete.bon);
        this.setTypesAutorise(new Class[]{type});
    }

    /**
     * Fait se reposer tous les occupants.
     */
    @Override
    public void executerActivites() {
        for (Personnage personnage : getPersonnages()) {
            personnage.seReposer();
        }
    }

    @Override
    public String toString(){
        return Couleur.ANSI_YELLOW + this.getClass().getSimpleName() + " (" + this.typesAutorise[0].getSimpleName() + ") " + Couleur.ANSI_WHITE + " (" + this.id + ")" + Couleur.ANSI_RESET;
    }
}
