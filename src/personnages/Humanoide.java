package personnages;

import _systeme.Couleur;

public abstract non-sealed class Humanoide extends Personnage{
    private boolean auTravail;
    public static final int FATIGUEMAX = 3;
    private static final int GAINM = 2;
    private static final int FATIGUEGAIN = 1;

    /**
     * Construit un humanoïde, qui n'est pas au travail.
     *
     * @param nom le nom du personnage
     * @param sexe le sexe du personnage
     * @param age l'âge du personnage
     * @param faim le niveau de faim initial
     * @param fatigue le niveau de fatigue initial
     * @param magie le niveau de magie de Noël initial
     */
    public Humanoide(String nom, String sexe, int age, int faim, int fatigue, int magie) {
        super(nom, sexe, age, faim, fatigue, magie);
        this.auTravail = false;
    }

    /**
     * Indique si l'humanoïde travaille.
     *
     * @return {@code true} s'il est au travail
     */
    public boolean estAuTravail() {
        return auTravail;
    }

    /**
     * Modifie l'état de travail.
     *
     * @param auTravail {@code true} si l'humanoïde travaille
     */
    public void setTravail(boolean auTravail) {
        this.auTravail = auTravail;
    }

    /**
     * Réagit à une farce : la magie augmente si l'humanoïde ne travaille pas.
     */
    @Override
    public void percevoirFarce() {
        if (!estAuTravail()) {
            augmenterMagie(2);
            System.out.println(Couleur.ANSI_WHITE + getNom() + " perçoit une farce et rit : la magie augmente !" + Couleur.ANSI_RESET);
        } else {
            System.out.println(Couleur.ANSI_WHITE + getNom() + " perçoit une farce mais est au travail." + Couleur.ANSI_RESET);
        }
    }
    
    /**
     * Fait travailler l'humanoïde s'il n'est pas trop fatigué : sa magie et sa fatigue augmentent.
     *
     * @return {@code true} s'il a travaillé, {@code false} s'il est trop fatigué
     */
    protected boolean executerTravail() {
        if (getFatigue() > FATIGUEMAX) {
            setTravail(false);
            System.out.println(Couleur.ANSI_WHITE + getNom() + " est trop fatigué pour travailler." + Couleur.ANSI_RESET);
            return false;
        }
        seMettreEnActivite();
        setTravail(true);
        augmenterMagie(GAINM);
        augmenterFatigue(FATIGUEGAIN);
        System.out.println(Couleur.ANSI_WHITE + getNom() + " travaille." + Couleur.ANSI_RESET);
        return true;
    }

    /**
     * Déplace l'humanoïde, qui quitte alors son travail.
     */
    @Override
    public void seDeplacer() {
        super.seDeplacer();
        setTravail(false);
    }
}