package personnages;

import _systeme.Couleur;

public final class Lycanthrope extends Creature implements EtreFantastique{
    /**
     * Construit un lycanthrope.
     *
     * @param nom le nom du personnage
     * @param sexe le sexe du personnage
     * @param age l'âge du personnage
     */
    public Lycanthrope(String nom, String sexe, int age) {
        super(nom, sexe, age, 0, 0, 10);
    }

    /**
     * Transforme le lycanthrope et augmente sa magie.
     */
    @Override
    public void etreFantastique() {
        seMettreEnActivite();
        augmenterMagie(2);
        System.out.println(Couleur.ANSI_WHITE + getNom() + " se transforme en être fantastique." + Couleur.ANSI_RESET);
    }

    /**
     * Donne la dangerosité du lycanthrope, supérieure aux autres créatures.
     *
     * @return le coefficient de dangerosité
     */
    @Override
    public double getDangerosite() { return 1.5; }
}

