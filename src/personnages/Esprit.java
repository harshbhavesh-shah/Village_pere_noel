package personnages;

import _systeme.Couleur;

public final class Esprit extends Creature implements EtreFantastique{
    /**
     * Construit un esprit.
     *
     * @param nom le nom du personnage
     * @param sexe le sexe du personnage
     * @param age l'âge du personnage
     */
    public Esprit(String nom, String sexe, int age) {
        super(nom, sexe, age, 0, 0, 10);
    }

    /**
     * Fait se manifester l'esprit et augmente sa magie.
     */
    @Override
    public void etreFantastique() {
        seMettreEnActivite();
        augmenterMagie(2);
        System.out.println(Couleur.ANSI_WHITE + getNom() + " se manifeste en être fantastique." + Couleur.ANSI_RESET);
    }
}