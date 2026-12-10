package personnages;

import _systeme.Couleur;

import java.util.ArrayList;
import java.util.Random;

public final class Lutin extends Humanoide implements EtreFantastique, PeutSeDivertir, PeutTravailler{

    private static final double PRANK_PROBABILITY = 0.1;
    private static final Random RANDOM = new Random();

    /**
     * Construit un lutin.
     *
     * @param name le nom du personnage
     * @param sex le sexe du personnage
     * @param age l'âge du personnage
     */
    public Lutin(String name, String sex, int age) {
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
        System.out.println(Couleur.ANSI_WHITE + getName() + " se comporte en être fantastique." + Couleur.ANSI_RESET);
        playPrank();
    }
    
    /**
     * Tente de faire une farce au hasard dans le bâtiment du lutin.
     *
     * @return la farce faite, ou {@code null} si aucune n'a eu lieu
     */
    public Farces playPrank() {
        if (getBuilding() == null || RANDOM.nextDouble() >= PRANK_PROBABILITY) {
            return null;
        }
        return playPrank(Farces.values()[RANDOM.nextInt(Farces.values().length)]);
    }

    /**
     * Fait une farce donnée aux autres occupants du bâtiment.
     *
     * @param prank la farce à faire
     * @return la farce faite, ou {@code null} si le lutin n'est dans aucun bâtiment
     */
    public Farces playPrank(Farces prank) {
        if (getBuilding() == null) {
            return null;
        }
        System.out.println(Couleur.ANSI_WHITE + getName() + " est un lutin farceur : " + prank.getDescription() + Couleur.ANSI_RESET);
        for (Personnage target : new ArrayList<>(getBuilding().getCharacters())) {
            if (target != this) {
                target.perceivePrank();
            }
        }
        return prank;
    }
}