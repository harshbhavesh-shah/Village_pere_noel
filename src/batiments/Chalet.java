package batiments;

import _systeme.Couleur;
import personnages.Humanoide;
import personnages.Personnage;

import java.util.Arrays;

public class Chalet extends Batiment{
    private final String sexe;

    /**
     * Construit un chalet non mixte.
     *
     * @param superficie la superficie du bâtiment
     * @param capacite le nombre maximal de personnages accueillis
     * @param sexe le sexe des occupants admis
     */
    public Chalet(int superficie, int capacite, String sexe) {
        super(superficie, capacite, Proprete.bon);
        this.sexe = sexe;
    }

    /**
     * Donne le sexe des occupants admis dans le chalet.
     *
     * @return le sexe admis
     */
    public String getSexe(){
        return this.sexe;
    }

    /**
     * Applique les règles d'accès communes et la règle de non-mixité.
     *
     * @param p le personnage à vérifier
     * @return {@code true} si le personnage peut entrer dans ce chalet
     */
    @Override
    public boolean peutAccueillir(Personnage p) {
        if (!super.peutAccueillir(p)) return false;
        return sexe.equals(p.getSexe());     // on ajoute la condition de dortoir non mixte
    } //rejoindre() défini dans la classe mere, appel peutAccueillir() directement

    /**
     * Fait se reposer les humanoïdes présents.
     */
    @Override
    public void executerActivites() {
        for (Personnage personnage : getPersonnages()) {
            if (personnage instanceof Humanoide) {
                personnage.seReposer();
            }
        }
    }

    @Override
    public String toString(){
        return Couleur.ANSI_YELLOW + this.getClass().getSimpleName() + " (" + this.getSexe() + ") " + Couleur.ANSI_WHITE + " (" + this.id + ")" + Couleur.ANSI_RESET;
    }
}
