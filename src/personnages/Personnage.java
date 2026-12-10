package personnages;

import batiments.Batiment;
import nourritures.Nourritures;
import _systeme.Couleur;

public abstract sealed class Personnage permits Humanoide, Creature {

    private static final int REST_RECOVERY = 2;

    private static int DEFAULT_ID = 0;

    private final int id;
    private final String name;
    private final String sex;
    private final int age;
    private int hunger = 0, fatigue = 0, magic = 0;
    private boolean resting;
    private boolean noisy;
    private Batiment building;

    /**
     * Construit un personnage.
     *
     * @param name le nom du personnage
     * @param sex le sexe du personnage
     * @param age l'âge du personnage
     * @param hunger le niveau de faim initial
     * @param fatigue le niveau de fatigue initial
     * @param magic le niveau de magie de Noël initial
     */
    public Personnage(String name, String sex, int age, int hunger, int fatigue, int magic) {
        this.name = name;
        this.sex = sex;
        this.age = age;
        this.hunger = hunger;
        this.fatigue = fatigue;
        this.magic = magic;
        this.id = DEFAULT_ID++;
    }

    /**
     * Donne l'identifiant unique du personnage
     *
     * @return (int) id
     */
    public int getId() {
        return id;
    }

    /**
     * Donne le nom du personnage.
     *
     * @return le nom
     */
    public String getName() { return name; }

    /**
     * Donne le sexe du personnage.
     *
     * @return le sexe
     */
    public String getSex() { return sex; }

    /**
     * Donne l'âge du personnage.
     *
     * @return l'âge
     */
    public int getAge() { return age; }

    /**
     * Donne le niveau de faim.
     *
     * @return le niveau de faim
     */
    public int getHunger() { return hunger; }

    /**
     * Donne le niveau de fatigue.
     *
     * @return le niveau de fatigue
     */
    public int getFatigue() { return fatigue; }

    /**
     * Donne le niveau de magie de Noël.
     *
     * @return le niveau de magie
     */
    public int getMagic() { return magic; }

    /**
     * Donne le bâtiment où se trouve le personnage.
     *
     * @return le bâtiment, ou {@code null} s'il n'est dans aucun
     */
    public Batiment getBuilding() { return building; }

    /**
     * Fait émettre un son : le personnage devient bruyant.
     */
    public void makeNoise() {
        System.out.println(this + Couleur.ANSI_PURPLE + " emmets un son..." + Couleur.ANSI_RESET);
        this.setNoisy(true);
    }

    /**
     * Déplace le personnage, ce qui met fin à son repos.
     */
    public void move() {
        becomeActive();
    }

    /**
     * Fait manger le personnage, ce qui diminue sa faim.
     *
     * @param food la nourriture consommée
     */
    public void eat(Nourritures food) {
        if (hunger > 0) {
            decreaseHunger(food.getNutrition());
        }
    }

    /**
     * Met le personnage au repos et diminue sa fatigue.
     */
    public void rest() {
        this.setResting(true);
        if (fatigue > 0) {
            decreaseFatigue(REST_RECOVERY);
        }
    }

    /**
     * Met fin au repos du personnage.
     */
    public void becomeActive() {
        this.setResting(false);
    }

    /**
     * Enregistre le bâtiment où se trouve le personnage.
     *
     * @param building le bâtiment, ou {@code null}
     */
    public void setBuilding(Batiment building) { this.building = building; }

    /**
     * Indique si le personnage se repose.
     *
     * @return {@code true} s'il est au repos
     */
    public boolean isResting() { return resting; }

    /**
     * Indique si le personnage fait du bruit.
     *
     * @return {@code true} s'il est bruyant
     */
    public boolean isNoisy() { return noisy; }

    /**
     * Modifie l'état bruyant.
     *
     * @param value {@code true} si le personnage est bruyant
     */
    protected void setNoisy(boolean value) { noisy = value; }

    /**
     * Modifie l'état de repos.
     *
     * @param value {@code true} si le personnage se repose
     */
    protected void setResting(boolean value) { resting = value; }


    /**
     * Remet le personnage au silence.
     */
    public void resetNoisy() {
        this.noisy = false;
    }

    /**
     * Diminue la magie de Noël.
     *
     * @param amount la quantité à retirer
     */
    public void decreaseMagic(int amount) {
        magic -= amount;
    }

    /**
     * Augmente la magie de Noël.
     *
     * @param amount la quantité à ajouter
     */
    public void increaseMagic(int amount) {
        magic += amount;
    }

    /**
     * Augmente la faim.
     *
     * @param amount la quantité à ajouter
     */
    public void increaseHunger(int amount) {
        hunger += amount;
    }

    /**
     * Augmente la fatigue.
     *
     * @param amount la quantité à ajouter
     */
    public void increaseFatigue(int amount) {
        fatigue += amount;
    }

    /**
     * Diminue la faim, sans descendre sous 0.
     *
     * @param amount la quantité à retirer
     */
    public void decreaseHunger(int amount){
        hunger = Math.max(0, hunger - amount);
    }

    /**
     * Diminue la fatigue, sans descendre sous 0.
     *
     * @param amount la quantité à retirer
     */
    public void decreaseFatigue(int amount){
        fatigue = Math.max(0, fatigue - amount);
    }

    /**
     * Fait réagir le personnage à une farce.
     */
    public abstract void perceivePrank();

    public String toString() {
        return Couleur.ANSI_BLUE + this.getClass().getSimpleName() + Couleur.ANSI_CYAN + " (" + this.id + ")" + Couleur.ANSI_RESET;
    }
}