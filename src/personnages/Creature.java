package personnages;

import batiments.Batiment;

public abstract non-sealed class Creature extends Personnage {
    /**
     * Construit une créature.
     *
     * @param name le nom du personnage
     * @param sex le sexe du personnage
     * @param age l'âge du personnage
     * @param hunger le niveau de faim initial
     * @param fatigue le niveau de fatigue initial
     * @param magic le niveau de magie de Noël initial
     */
    public Creature(String name, String sex, int age, int hunger, int fatigue, int magic) {
        super(name, sex, age, hunger, fatigue, magic);
    }

    /** Selon la dangerosité (ou l'agressivité) de la creature sera la chance de devorer.
     * Les lycanthropes auront une valeur plus haute (override la methode) ;
     * à ajouter comme attribut ou constant si besoin.
     *
     * @return le coefficient de dangerosité de la créature
     */
    public double getDangerousness() { return 1.0; }

    /**
     * Réagit à une farce : la magie de la créature diminue de 1.
     */
    public void perceivePrank(){
        decreaseMagic(1);
    }

    /**
     * Dévore un humanoïde : la victime est retirée du bâtiment et les humanoïdes témoins perdent de la magie.
     *
     * @param victim l'humanoïde dévoré
     * @param building le bâtiment où a lieu la scène
     */
    public void devour(Humanoide victim, Batiment building) {
        building.removeCharacter(victim);
        for (Personnage p : building.getCharacters()) {
            if (p instanceof Humanoide witness) {
                witness.decreaseMagic(50);
            }
        }
    }
}