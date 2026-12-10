package personnages;

import _systeme.Couleur;

public final class Esprit extends Creature implements EtreFantastique{
    /**
     * Construit un esprit.
     *
     * @param name le nom du personnage
     * @param sex le sexe du personnage
     * @param age l'âge du personnage
     */
    public Esprit(String name, String sex, int age) {
        super(name, sex, age, 0, 0, 10);
    }

    /**
     * Fait se manifester l'esprit et augmente sa magie.
     */
    @Override
    public void beFantastic() {
        becomeActive();
        increaseMagic(2);
        System.out.println(Couleur.ANSI_WHITE + getName() + " se manifeste en être fantastique." + Couleur.ANSI_RESET);
    }
}