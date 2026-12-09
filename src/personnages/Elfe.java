package personnages;

public final class Elfe extends Humanoide implements PeutTravailler{
    /**
     * Construit un elfe.
     *
     * @param nom le nom du personnage
     * @param sexe le sexe du personnage
     * @param age l'âge du personnage
     */
    public Elfe(String nom, String sexe, int age) {
        super(nom, sexe, age, 0, 0, 10);
    }

    /**
     * Fait travailler l'elfe, s'il n'est pas trop fatigué.
     */
    @Override
    public void travailler() {
        executerTravail();
    }
}