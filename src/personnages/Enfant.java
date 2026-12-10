package personnages;

import _systeme.Couleur;

public final class Enfant extends Humanoide implements PeutSeDivertir{
    /**
     * Construit un enfant.
     *
     * @param nom le nom du personnage
     * @param sexe le sexe du personnage
     * @param age l'âge du personnage
     */
    public Enfant(String nom, String sexe, int age) {
        super(nom, sexe, age, 0, 0, 10);
    }

    /**
     * Augmente la magie du double de la valeur donnée.
     *
     * @param delta la quantité avant doublement
     */
    @Override
    public void augmenterMagie(int delta) {
        super.augmenterMagie(delta * 2);
    }

    /**
     * Fait se divertir l'enfant, ce qui augmente sa magie.
     */
    @Override
    public void seDivertir() {
        seMettreEnActivite();
        setTravail(false);
        augmenterMagie(2);
        System.out.println(Couleur.ANSI_WHITE + getNom() + " se divertit." + Couleur.ANSI_RESET);
    }

    /**
     * Déplace l'enfant, qui se divertit en chemin.
     */
    @Override
    public void seDeplacer() {
        super.seDeplacer();
        seDivertir();
    }
}