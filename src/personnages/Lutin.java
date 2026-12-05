package personnages;

import java.util.ArrayList;
import java.util.Random;

public class Lutin extends Humanoide implements EtreFantastique, SeDivertir, Travailler{

    private static final double PROBABILITE_FARCE = 0.1;
    private static final Random RANDOM = new Random();

    public Lutin(String nom, String sexe, int age) {
        super(nom, sexe, age, 0, 0, 10);
    }

    @Override
    public void seDivertir() {
        seMettreEnActivite();
        setTravail(false);
        augmenterMagie(2);
        faireFarce();
    }

    @Override
    public void travailler() {
        executerTravail();
    }

    @Override
    public void etreFantastique() {
        seMettreEnActivite();
        setTravail(false);
        augmenterMagie(2);
        System.out.println(getNom() + " se comporte en être fantastique.");
        faireFarce();
    }
    
    public Farces faireFarce() {
        if (getBatiment() == null || RANDOM.nextDouble() >= PROBABILITE_FARCE) {
            return null;
        }
        return faireFarce(Farces.values()[RANDOM.nextInt(Farces.values().length)]);
    }

    public Farces faireFarce(Farces farce) {
        if (getBatiment() == null) {
            return null;
        }
        System.out.println(getNom() + " est un lutin farceur : " + farce.getDescription());
        for (Personnage cible : new ArrayList<>(getBatiment().getPersonnages())) {
            if (cible != this) {
                cible.percevoirFarce();
            }
        }
        return farce;
    }
}