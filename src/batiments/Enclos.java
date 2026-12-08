package batiments;

import personnages.Personnage;
import personnages.SeDivertir;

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
        this.setCategorieAutorise(type);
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
}
