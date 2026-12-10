package personnages;

import _systeme.Couleur;

public final class Enfant extends Humanoide implements PeutSeDivertir{
    /**
     * Construit un enfant.
     *
     * @param name le nom du personnage
     * @param sex le sexe du personnage
     * @param age l'âge du personnage
     */
    public Enfant(String name, String sex, int age) {
        super(name, sex, age, 0, 0, 10);
    }

    /**
     * Augmente la magie du double de la valeur donnée.
     *
     * @param delta la quantité avant doublement
     */
    @Override
    public void increaseMagic(int delta) {
        super.increaseMagic(delta * 2);
    }

    /**
     * Fait se divertir l'enfant, ce qui augmente sa magie.
     */
    @Override
    public void haveFun() {
        becomeActive();
        setWorking(false);
        increaseMagic(2);
        System.out.println(Couleur.ANSI_WHITE + getName() + " se divertit." + Couleur.ANSI_RESET);
    }

    /**
     * Déplace l'enfant, qui se divertit en chemin.
     */
    @Override
    public void move() {
        super.move();
        haveFun();
    }
}