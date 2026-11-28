package personnages;

import batiments.Batiment;

public abstract class Creature extends Personnage {
    public Creature(String nom, String sexe, int age, int faim, int fatigue, int magie) {
        super(nom, sexe, age, faim, fatigue, magie);
    }

    /** Selon la dangerosité (ou l'agressivité) de la creature sera la chance de devorer.
     * Les lycanthropes auront une valeur plus haute (override la methode) ;
     * à ajouter comme attribut ou constant si besoin.
     **/
    public double getDangerosite() { return 1.0; }

    public void percevoirFarce(){
        baisserMagie(1);
    }

    public void devorer(Humanoide victime, Batiment batiment) {
        batiment.retirerPersonnage(victime);
        for (Personnage p : batiment.getPersonnages()) {
            if (p instanceof Humanoide temoin) {
                temoin.baisserMagie(5);   // "drastically": pick a big value
            }
        }
    }
}