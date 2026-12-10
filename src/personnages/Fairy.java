package personnages;

import _systeme.Color;

public final class Fairy extends Humanoid implements isFantastic, Worker {

    /**
     * Construit une fée.
     *
     * @param name le nom du personnage
     * @param sex le sexe du personnage
     * @param age l'âge du personnage
     */
    public Fairy(String name, String sex, int age) {
        super(name, sex, age, 0, 0, 10);
    }

    /**
     * Fait travailler la fée, si elle n'est pas trop fatiguée.
     */
    @Override
    public void work() {
        doWork();
    }

    /**
     * Fait agir la fée en être fantastique et augmente sa magie.
     */
    @Override
    public void beFantastic() {
        becomeActive();
        setWorking(false);
        increaseMagic(2);
        System.out.println(Color.ANSI_WHITE + getName() + " se comporte en être fantastique." + Color.ANSI_RESET);
    }
}
