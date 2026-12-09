package personnages;

import batiments.Batiment;

public abstract non-sealed class Creature extends Personnage {
    /**
     * Construit une créature.
     *
     * @param nom le nom du personnage
     * @param sexe le sexe du personnage
     * @param age l'âge du personnage
     * @param faim le niveau de faim initial
     * @param fatigue le niveau de fatigue initial
     * @param magie le niveau de magie de Noël initial
     */
    public Creature(String nom, String sexe, int age, int faim, int fatigue, int magie) {
        super(nom, sexe, age, faim, fatigue, magie);
    }

    /** Selon la dangerosité (ou l'agressivité) de la creature sera la chance de devorer.
     * Les lycanthropes auront une valeur plus haute (override la methode) ;
     * à ajouter comme attribut ou constant si besoin.
     *
     * @return le coefficient de dangerosité de la créature
     */
    public double getDangerosite() { return 1.0; }

    /**
     * Réagit à une farce : la magie de la créature diminue de 1.
     */
    public void percevoirFarce(){
        baisserMagie(1);
    }

    /**
     * Dévore un humanoïde : la victime est retirée du bâtiment et les humanoïdes témoins perdent de la magie.
     *
     * @param victime l'humanoïde dévoré
     * @param batiment le bâtiment où a lieu la scène
     */
    public void devorer(Humanoide victime, Batiment batiment) {
        batiment.retirerPersonnage(victime);
        for (Personnage p : batiment.getPersonnages()) {
            if (p instanceof Humanoide temoin) {
                temoin.baisserMagie(5);   // "drastically": pick a big value
            }
        }
    }
}