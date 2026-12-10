package personnages;

import _systeme.Couleur;

import java.util.ArrayList;
import java.util.Random;

public final class Lutin extends Humanoide implements EtreFantastique, PeutSeDivertir, PeutTravailler{

    private static final double PROBABILITE_FARCE = 0.1;
    private static final Random RANDOM = new Random();

    /**
     * Construit un lutin.
     *
     * @param nom le nom du personnage
     * @param sexe le sexe du personnage
     * @param age l'âge du personnage
     */
    public Lutin(String nom, String sexe, int age) {
        super(nom, sexe, age, 0, 0, 10);
    }

    /**
     * Fait se divertir le lutin, qui peut en profiter pour faire une farce.
     */
    @Override
    public void seDivertir() {
        seMettreEnActivite();
        setTravail(false);
        augmenterMagie(2);
        faireFarce();
    }

    /**
     * Fait travailler le lutin, s'il n'est pas trop fatigué.
     */
    @Override
    public void travailler() {
        executerTravail();
    }

    /**
     * Fait agir le lutin en être fantastique, avec une farce possible.
     */
    @Override
    public void etreFantastique() {
        seMettreEnActivite();
        setTravail(false);
        augmenterMagie(2);
        System.out.println(Couleur.ANSI_WHITE + getNom() + " se comporte en être fantastique." + Couleur.ANSI_RESET);
        faireFarce();
    }
    
    /**
     * Tente de faire une farce au hasard dans le bâtiment du lutin.
     *
     * @return la farce faite, ou {@code null} si aucune n'a eu lieu
     */
    public Farces faireFarce() {
        if (getBatiment() == null || RANDOM.nextDouble() >= PROBABILITE_FARCE) {
            return null;
        }
        return faireFarce(Farces.values()[RANDOM.nextInt(Farces.values().length)]);
    }

    /**
     * Fait une farce donnée aux autres occupants du bâtiment.
     *
     * @param farce la farce à faire
     * @return la farce faite, ou {@code null} si le lutin n'est dans aucun bâtiment
     */
    public Farces faireFarce(Farces farce) {
        if (getBatiment() == null) {
            return null;
        }
        System.out.println(Couleur.ANSI_WHITE + getNom() + " est un lutin farceur : " + farce.getDescription() + Couleur.ANSI_RESET);
        for (Personnage cible : new ArrayList<>(getBatiment().getPersonnages())) {
            if (cible != this) {
                cible.percevoirFarce();
            }
        }
        return farce;
    }
}