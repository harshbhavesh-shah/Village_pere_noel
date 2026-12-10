package personnages;

import _systeme.Couleur;

public abstract non-sealed class Humanoide extends Personnage{
    private boolean working;
    public static final int MAX_FATIGUE = 3;
    private static final int MAGIC_GAIN = 2;
    private static final int FATIGUE_GAIN = 1;

    /**
     * Construit un humanoïde, qui n'est pas au travail.
     *
     * @param name le nom du personnage
     * @param sex le sexe du personnage
     * @param age l'âge du personnage
     * @param hunger le niveau de faim initial
     * @param fatigue le niveau de fatigue initial
     * @param magic le niveau de magie de Noël initial
     */
    public Humanoide(String name, String sex, int age, int hunger, int fatigue, int magic) {
        super(name, sex, age, hunger, fatigue, magic);
        this.working = false;
    }

    /**
     * Indique si l'humanoïde travaille.
     *
     * @return {@code true} s'il est au travail
     */
    public boolean isWorking() {
        return working;
    }

    /**
     * Modifie l'état de travail.
     *
     * @param working {@code true} si l'humanoïde travaille
     */
    public void setWorking(boolean working) {
        this.working = working;
    }

    /**
     * Réagit à une farce : la magie augmente si l'humanoïde ne travaille pas.
     */
    @Override
    public void perceivePrank() {
        if (!isWorking()) {
            increaseMagic(2);
            System.out.println(Couleur.ANSI_WHITE + getName() + " perçoit une farce et rit : la magie augmente !" + Couleur.ANSI_RESET);
        } else {
            System.out.println(Couleur.ANSI_WHITE + getName() + " perçoit une farce mais est au travail." + Couleur.ANSI_RESET);
        }
    }
    
    /**
     * Fait travailler l'humanoïde s'il n'est pas trop fatigué : sa magie et sa fatigue augmentent.
     *
     * @return {@code true} s'il a travaillé, {@code false} s'il est trop fatigué
     */
    protected boolean doWork() {
        if (getFatigue() > MAX_FATIGUE) {
            setWorking(false);
            System.out.println(Couleur.ANSI_WHITE + getName() + " est trop fatigué pour travailler." + Couleur.ANSI_RESET);
            return false;
        }
        becomeActive();
        setWorking(true);
        increaseMagic(MAGIC_GAIN);
        increaseFatigue(FATIGUE_GAIN);
        System.out.println(Couleur.ANSI_WHITE + getName() + " travaille." + Couleur.ANSI_RESET);
        return true;
    }

    /**
     * Déplace l'humanoïde, qui quitte alors son travail.
     */
    @Override
    public void move() {
        super.move();
        setWorking(false);
    }
}