package personnages;

import _systeme.Couleur;
import nourritures.Nourritures;

public final class BonshommeDeNeige extends Creature implements EtreFantastique{
    /**
     * Construit un bonhomme de neige.
     *
     * @param nom le nom du personnage
     * @param sexe le sexe du personnage
     * @param age l'âge du personnage
     */
    public BonshommeDeNeige(String nom, String sexe, int age) {
        super(nom, sexe, age, 0, 0, 10);
    }
    private int vie = 5;

    /**
     * Donne les points de vie restants.
     *
     * @return les points de vie
     */
    public int getVie() { return vie; }

    /**
     * Indique si le bonhomme de neige a fondu.
     *
     * @return {@code true} s'il n'a plus de points de vie
     */
    public boolean estFondu() { return vie <= 0; }

    /**
     * Fait fondre le bonhomme de neige ; une fois fondu, il perd sa magie.
     *
     * @param valeur le nombre de points de vie perdus
     */
    public void fondre(int valeur) {
        if (estFondu()) return;
        vie = Math.max(0, vie - valeur);
        System.out.println(Couleur.ANSI_WHITE + getNom() + " fond un peu... (vie=" + vie + ")" + Couleur.ANSI_RESET);
        if (estFondu()) {
            baisserMagie(getMagie());
            System.out.println(Couleur.ANSI_RED + getNom() + " n'est plus qu'une flaque d'eau et un chapeau..." + Couleur.ANSI_RESET);
        }
    }

    /**
     * Fait manger le bonhomme de neige, ce qui le fait aussi fondre d'un point.
     *
     * @param nourriture la nourriture consommée
     */
    @Override
    public void seRestaurer(Nourritures nourriture) {
        if (getFaim() > 0) {
            diminuerFaim(nourriture.getNutrition());
        }
        fondre(1);
    }

    /**
     * Anime le bonhomme de neige et augmente sa magie, s'il n'est pas fondu.
     */
    @Override
    public void etreFantastique() {
        if (estFondu()) {
            System.out.println(Couleur.ANSI_WHITE + getNom() + " est fondu : plus de magie possible." + Couleur.ANSI_RESET);
            return;
        }
        seMettreEnActivite();
        augmenterMagie(2);
        System.out.println(Couleur.ANSI_WHITE + getNom() + " s'anime en être fantastique." + Couleur.ANSI_RESET);
    }
}