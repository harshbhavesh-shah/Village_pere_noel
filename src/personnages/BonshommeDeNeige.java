package personnages;

import nourritures.Nourritures;

public class BonshommeDeNeige extends Creature implements EtreFantastique{
    public BonshommeDeNeige(String nom, String sexe, int age) {
        super(nom, sexe, age, 0, 0, 10);
    }
    private int vie = 5;

    public int getVie() { return vie; }
    public boolean estFondu() { return vie <= 0; }

    public void fondre(int valeur) {
        if (estFondu()) return;
        vie = Math.max(0, vie - valeur);
        System.out.println(getNom() + " fond un peu... (vie=" + vie + ")");
        if (estFondu()) {
            baisserMagie(getMagie());
            System.out.println(getNom() + " n'est plus qu'une flaque d'eau et un chapeau...");
        }
    }
    @Override
    public void seRestaurer(Nourritures nourriture) {
        if (getFaim() > 0) {
            diminuerFaim(nourriture.getNutrition());
        }
        fondre(1);
    }

    @Override
    public void etreFantastique() {
        if (estFondu()) {
            System.out.println(getNom() + " est fondu : plus de magie possible.");
            return;
        }
        seMettreEnActivite();
        augmenterMagie(2);
        System.out.println(getNom() + " s'anime en être fantastique.");
    }
}