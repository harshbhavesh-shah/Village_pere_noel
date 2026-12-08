package personnages;

import batiments.Batiment;
import nourritures.Nourritures;

public abstract class Personnage {

    private static final int RECUPERATION_REPOS = 2;

    private final String nom;
    private final String sexe;
    private final int age;
    private int faim = 0, fatigue = 0, magie = 0;
    private boolean enRepos;
    private boolean bruyant;
    private Batiment batiment;

    public Personnage(String nom, String sexe, int age, int faim, int fatigue, int magie) {
        this.nom = nom;
        this.sexe = sexe;
        this.age = age;
        this.faim = faim;
        this.fatigue = fatigue;
        this.magie = magie;
    }

    public String getNom() { return nom; }
    public String getSexe() { return sexe; }
    public int getAge() { return age; }
    public int getFaim() { return faim; }
    public int getFatigue() { return fatigue; }
    public int getMagie() { return magie; }
    public Batiment getBatiment() { return batiment; }

    public void emettreSon() {
        this.setBruyant(true);
    }

    public void seDeplacer() {
        seMettreEnActivite();
    }

    public void seRestaurer(Nourritures nourriture) {
        if (faim > 0) {
            diminuerFaim(nourriture.getNutrition());
        }
    }

    public void seReposer() {
        this.setEnRepos(true);
        if (fatigue > 0) {
            diminuerFatigue(RECUPERATION_REPOS);
        }
    }

    public void seMettreEnActivite() {
        this.setEnRepos(false);
    }

    public void setBatiment(Batiment batiment) { this.batiment = batiment; }
    public boolean estEnRepos() { return enRepos; }
    public boolean estBruyant() { return bruyant; }
    protected void setBruyant(boolean bool) { bruyant = bool; }
    protected void setEnRepos(boolean bool) { enRepos = bool; }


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
    public void diminuerFaim(int valeur){
        faim = Math.max(0, faim - valeur);
    }
    public void diminuerFatigue(int valeur){
        fatigue = Math.max(0, fatigue - valeur);
    }
    public abstract void percevoirFarce();
}