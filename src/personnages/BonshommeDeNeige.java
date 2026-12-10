package personnages;

import _systeme.Couleur;
import nourritures.Nourritures;

public final class BonshommeDeNeige extends Creature implements EtreFantastique{
    /**
     * Construit un bonhomme de neige.
     *
     * @param name le nom du personnage
     * @param sex le sexe du personnage
     * @param age l'âge du personnage
     */
    public BonshommeDeNeige(String name, String sex, int age) {
        super(name, sex, age, 0, 0, 10);
    }
    private int life = 5;

    /**
     * Donne les points de vie restants.
     *
     * @return les points de vie
     */
    public int getLife() { return life; }

    /**
     * Indique si le bonhomme de neige a fondu.
     *
     * @return {@code true} s'il n'a plus de points de vie
     */
    public boolean isMelted() { return life <= 0; }

    /**
     * Fait fondre le bonhomme de neige ; une fois fondu, il perd sa magie.
     *
     * @param amount le nombre de points de vie perdus
     */
    public void melt(int amount) {
        if (isMelted()) return;
        life = Math.max(0, life - amount);
        System.out.println(Couleur.ANSI_WHITE + getName() + " fond un peu... (vie=" + life + ")" + Couleur.ANSI_RESET);
        if (isMelted()) {
            decreaseMagic(getMagic());
            System.out.println(Couleur.ANSI_RED + getName() + " n'est plus qu'une flaque d'eau et un chapeau..." + Couleur.ANSI_RESET);
        }
    }

    /**
     * Fait manger le bonhomme de neige, ce qui le fait aussi fondre d'un point.
     *
     * @param food la nourriture consommée
     */
    @Override
    public void eat(Nourritures food) {
        if (getHunger() > 0) {
            decreaseHunger(food.getNutrition());
        }
        melt(1);
    }

    /**
     * Anime le bonhomme de neige et augmente sa magie, s'il n'est pas fondu.
     */
    @Override
    public void beFantastic() {
        if (isMelted()) {
            System.out.println(Couleur.ANSI_WHITE + getName() + " est fondu : plus de magie possible." + Couleur.ANSI_RESET);
            return;
        }
        becomeActive();
        increaseMagic(2);
        System.out.println(Couleur.ANSI_WHITE + getName() + " s'anime en être fantastique." + Couleur.ANSI_RESET);
    }
}