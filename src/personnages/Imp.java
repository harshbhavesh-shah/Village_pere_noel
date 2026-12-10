package personnages;

import _systeme.Color;

import java.util.ArrayList;
import java.util.Random;

public final class Imp extends Humanoid implements IsFantastic, Entertainable, Worker {

    private static final double PRANK_PROBABILITY = 0.1;
    private static final Random RANDOM = new Random();

    /**
     * Construit un lutin.
     *
     * @param name le nom du personnage
     * @param sex le sexe du personnage
     * @param age l'âge du personnage
     */
    public Imp(String name, String sex, int age) {
        super(name, sex, age, 0, 0, 10);
    }

    /**
     * Fait se divertir le lutin, qui peut en profiter pour faire une farce.
     */
    @Override
    public void haveFun() {
        becomeActive();
        setWorking(false);
        increaseMagic(2);
        playPrank();
    }

    /**
     * Fait travailler le lutin, s'il n'est pas trop fatigué.
     */
    @Override
    public void work() {
        doWork();
    }

    /**
     * Fait agir le lutin en être fantastique, avec une farce possible.
     */
    @Override
    public void beFantastic() {
        becomeActive();
        setWorking(false);
        increaseMagic(2);
        System.out.println(Color.ANSI_WHITE + getName() + " se comporte en être fantastique." + Color.ANSI_RESET);
        playPrank();
    }
    
    /**
     * Tente de faire une farce au hasard dans le bâtiment du lutin.
     *
     * @return la farce faite, ou {@code null} si aucune n'a eu lieu
     */
    public Pranks playPrank() {
        if (getBuilding() == null || RANDOM.nextDouble() >= PRANK_PROBABILITY) {
            return null;
        }
        return playPrank(Pranks.values()[RANDOM.nextInt(Pranks.values().length)]);
    }

    /**
     * Fait une farce donnée aux autres occupants du bâtiment.
     *
     * @param prank la farce à faire
     * @return la farce faite, ou {@code null} si le lutin n'est dans aucun bâtiment
     */
    public Pranks playPrank(Pranks prank) {
        if (getBuilding() == null) {
            return null;
        }
        System.out.println(Color.ANSI_WHITE + getName() + " est un lutin farceur : " + prank.getDescription() + Color.ANSI_RESET);
        for (Character target : new ArrayList<>(getBuilding().getCharacters())) {
            if (target != this) {
                target.perceivePrank();
            }
        }
        return prank;
    }
}