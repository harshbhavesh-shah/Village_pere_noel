package personnages;

public final class Reindeer extends Creature {
    /**
     * Construit un renne.
     *
     * @param name le nom du personnage
     * @param sex le sexe du personnage
     * @param age l'âge du personnage
     */
    public Reindeer(String name, String sex, int age) {
        super(name, sex, age, 0, 0, 10);
    }

}