package personnages;

public final class Elfe extends Humanoide implements PeutTravailler{
    /**
     * Construit un elfe.
     *
     * @param name le nom du personnage
     * @param sex le sexe du personnage
     * @param age l'âge du personnage
     */
    public Elfe(String name, String sex, int age) {
        super(name, sex, age, 0, 0, 10);
    }

    /**
     * Fait travailler l'elfe, s'il n'est pas trop fatigué.
     */
    @Override
    public void work() {
        doWork();
    }
}