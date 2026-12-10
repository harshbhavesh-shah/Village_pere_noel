package personnages;

import _systeme.Couleur;

public final class Fee extends Humanoide implements EtreFantastique, PeutTravailler{

    /**
     * Construit une fée.
     *
     * @param nom le nom du personnage
     * @param sexe le sexe du personnage
     * @param age l'âge du personnage
     */
    public Fee(String nom, String sexe, int age) {
        super(nom, sexe, age, 0, 0, 10);
    }

    /**
     * Fait travailler la fée, si elle n'est pas trop fatiguée.
     */
    @Override
    public void travailler() {
        executerTravail();
    }

    /**
     * Fait agir la fée en être fantastique et augmente sa magie.
     */
    @Override
    public void etreFantastique() {
        seMettreEnActivite();
        setTravail(false);
        augmenterMagie(2);
        System.out.println(Couleur.ANSI_WHITE + getNom() + " se comporte en être fantastique." + Couleur.ANSI_RESET);
    }
}
