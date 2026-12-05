package personnages;

public abstract class Humanoide extends Personnage{
    private boolean auTravail;
    public static final int FATIGUEMAX = 3;
    private static final int GAINM = 2;
    private static final int FATIGUEGAIN = 1;

    public Humanoide(String nom, String sexe, int age, int faim, int fatigue, int magie) {
        super(nom, sexe, age, faim, fatigue, magie);
        this.auTravail = false;
    }

    public boolean estAuTravail() {
        return auTravail;
    }

    public void setTravail(boolean auTravail) {
        this.auTravail = auTravail;
    }

    @Override
    public void percevoirFarce() {
        if (!estAuTravail()) {
            augmenterMagie(2);
            System.out.println(getNom() + " perçoit une farce et rit : la magie augmente !");
        } else {
            System.out.println(getNom() + " perçoit une farce mais est au travail.");
        }
    }
    
    protected boolean executerTravail() {
        if (getFatigue() > FATIGUEMAX) {
            setTravail(false);
            System.out.println(getNom() + " est trop fatigué pour travailler.");
            return false;
        }
        seMettreEnActivite();
        setTravail(true);
        augmenterMagie(GAINM);
        augmenterFatigue(FATIGUEGAIN);
        System.out.println(getNom() + " travaille.");
        return true;
    }

    @Override
    public void seDeplacer() {
        super.seDeplacer();
        setTravail(false);
    }
}