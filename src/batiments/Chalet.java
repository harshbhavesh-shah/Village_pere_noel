package batiments;

import _systeme.Couleur;
import personnages.Humanoide;
import personnages.Personnage;

import java.util.Arrays;

public class Chalet extends Batiment{
    private final String sex;

    /**
     * Construit un chalet non mixte.
     *
     * @param area la superficie du bâtiment
     * @param capacity le nombre maximal de personnages accueillis
     * @param sex le sexe des occupants admis
     */
    public Chalet(int area, int capacity, String sex) {
        super(area, capacity, Proprete.bon);
        this.sex = sex;
    }

    /**
     * Donne le sexe des occupants admis dans le chalet.
     *
     * @return le sexe admis
     */
    public String getSex(){
        return this.sex;
    }

    /**
     * Applique les règles d'accès communes et la règle de non-mixité.
     *
     * @param p le personnage à vérifier
     * @return {@code true} si le personnage peut entrer dans ce chalet
     */
    @Override
    public boolean canAccept(Personnage p) {
        if (!super.canAccept(p)) return false;
        return sex.equals(p.getSex());     // on ajoute la condition de dortoir non mixte
    } //join() défini dans la classe mere, appel canAccept() directement

    /**
     * Fait se reposer les humanoïdes présents.
     */
    @Override
    public void runActivities() {
        for (Personnage character : getCharacters()) {
            if (character instanceof Humanoide) {
                character.rest();
            }
        }
    }

    @Override
    public String toString(){
        return Couleur.ANSI_YELLOW + this.getClass().getSimpleName() + " (" + this.getSex() + ") " + Couleur.ANSI_WHITE + " (" + this.id + ")" + Couleur.ANSI_RESET;
    }
}
