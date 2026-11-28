package personnages;

public abstract class Personnage {

    private String nom, sexe;
    private int age, faim = 0, fatigue = 0, magie = 0;
    private boolean enRepos;
    private boolean bruyant;

    public Personnage(String nom, String sexe, int age, int faim, int fatigue, int magie) {
        this.nom = nom;
        this.sexe = sexe;
        this.age = age;
        this.faim = faim;
        this.fatigue = fatigue;
        this.magie = magie;
    }

    public String getSexe() {
        return sexe;
    }

    public void emettreSon() {
        this.setBruyant(true);
    }

    public void seDeplacer() {
    }

    public void seRestaurer() {
    }

    public void seReposer() {
        this.setEnRepos(true);
    }

    public void seMettreEnActivite() {
        this.setEnRepos(false);
    }

    protected void setEnRepos(boolean bool) { enRepos = bool; }

    protected void setBruyant(boolean bool) { bruyant = bool; }

    public boolean estEnRepos() { return enRepos; }

    public boolean estBruyant() { return bruyant; }

    public void resetBruyant() {
        this.bruyant = false;
    }

    public void baisserMagie(int valeur) {
        magie -= valeur;
    }

    public void augmenterMagie(int valeur) {
        magie += valeur;
    }

    public void augmenterFaim(int valeur) {
        faim += valeur;
    }

    public void augmenterFatigue(int valeur) {
        fatigue += valeur;
    }
}