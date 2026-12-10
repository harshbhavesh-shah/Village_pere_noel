package personnages;

import _systeme.Color;

public final class Werewolf extends Creature implements isFantastic {
    /**
     * Construit un lycanthrope.
     *
     * @param name le nom du personnage
     * @param sex le sexe du personnage
     * @param age l'âge du personnage
     */
    public Werewolf(String name, String sex, int age) {
        super(name, sex, age, 0, 0, 10);
    }

    /**
     * Transforme le lycanthrope et augmente sa magie.
     */
    @Override
    public void beFantastic() {
        becomeActive();
        increaseMagic(2);
        System.out.println(Color.ANSI_WHITE + getName() + " se transforme en être fantastique." + Color.ANSI_RESET);
    }

    /**
     * Donne la dangerosité du lycanthrope, supérieure aux autres créatures.
     *
     * @return le coefficient de dangerosité
     */
    @Override
    public double getDangerousness() { return 1.5; }
}

