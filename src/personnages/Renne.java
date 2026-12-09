package personnages;

public final class Renne extends Creature {
    /**
     * Construit un renne.
     *
     * @param nom le nom du personnage
     * @param sexe le sexe du personnage
     * @param age l'âge du personnage
     */
    public Renne(String nom, String sexe, int age) {
        super(nom, sexe, age, 0, 0, 10);
    }

}