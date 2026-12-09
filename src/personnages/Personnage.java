package personnages;

import batiments.Batiment;
import nourritures.Nourritures;
import _systeme.Couleur;

public abstract sealed class Personnage permits Humanoide, Creature {

    private static final int RECUPERATION_REPOS = 2;

    private static int DEFAULT_ID = 0;

    private final int id;
    private final String nom;
    private final String sexe;
    private final int age;
    private int faim = 0, fatigue = 0, magie = 0;
    private boolean enRepos;
    private boolean bruyant;
    private Batiment batiment;

    /**
     * Construit un personnage.
     *
     * @param nom le nom du personnage
     * @param sexe le sexe du personnage
     * @param age l'âge du personnage
     * @param faim le niveau de faim initial
     * @param fatigue le niveau de fatigue initial
     * @param magie le niveau de magie de Noël initial
     */
    public Personnage(String nom, String sexe, int age, int faim, int fatigue, int magie) {
        this.nom = nom;
        this.sexe = sexe;
        this.age = age;
        this.faim = faim;
        this.fatigue = fatigue;
        this.magie = magie;
        this.id = DEFAULT_ID++;
    }

    /**
     * Donne l'identifiant unique du personnage
     *
     * @return (int) id
     */
    public int getId() {
        return id;
    }

    /**
     * Donne le nom du personnage.
     *
     * @return le nom
     */
    public String getNom() { return nom; }

    /**
     * Donne le sexe du personnage.
     *
     * @return le sexe
     */
    public String getSexe() { return sexe; }

    /**
     * Donne l'âge du personnage.
     *
     * @return l'âge
     */
    public int getAge() { return age; }

    /**
     * Donne le niveau de faim.
     *
     * @return le niveau de faim
     */
    public int getFaim() { return faim; }

    /**
     * Donne le niveau de fatigue.
     *
     * @return le niveau de fatigue
     */
    public int getFatigue() { return fatigue; }

    /**
     * Donne le niveau de magie de Noël.
     *
     * @return le niveau de magie
     */
    public int getMagie() { return magie; }

    /**
     * Donne le bâtiment où se trouve le personnage.
     *
     * @return le bâtiment, ou {@code null} s'il n'est dans aucun
     */
    public Batiment getBatiment() { return batiment; }

    /**
     * Fait émettre un son : le personnage devient bruyant.
     */
    public void emettreSon() {
        System.out.println(this + Couleur.ANSI_PURPLE + " emmets un son..." + Couleur.ANSI_RESET);
        this.setBruyant(true);
    }

    /**
     * Déplace le personnage, ce qui met fin à son repos.
     */
    public void seDeplacer() {
        seMettreEnActivite();
    }

    /**
     * Fait manger le personnage, ce qui diminue sa faim.
     *
     * @param nourriture la nourriture consommée
     */
    public void seRestaurer(Nourritures nourriture) {
        if (faim > 0) {
            diminuerFaim(nourriture.getNutrition());
        }
    }

    /**
     * Met le personnage au repos et diminue sa fatigue.
     */
    public void seReposer() {
        this.setEnRepos(true);
        if (fatigue > 0) {
            diminuerFatigue(RECUPERATION_REPOS);
        }
    }

    /**
     * Met fin au repos du personnage.
     */
    public void seMettreEnActivite() {
        this.setEnRepos(false);
    }

    /**
     * Enregistre le bâtiment où se trouve le personnage.
     *
     * @param batiment le bâtiment, ou {@code null}
     */
    public void setBatiment(Batiment batiment) { this.batiment = batiment; }

    /**
     * Indique si le personnage se repose.
     *
     * @return {@code true} s'il est au repos
     */
    public boolean estEnRepos() { return enRepos; }

    /**
     * Indique si le personnage fait du bruit.
     *
     * @return {@code true} s'il est bruyant
     */
    public boolean estBruyant() { return bruyant; }

    /**
     * Modifie l'état bruyant.
     *
     * @param bool {@code true} si le personnage est bruyant
     */
    protected void setBruyant(boolean bool) { bruyant = bool; }

    /**
     * Modifie l'état de repos.
     *
     * @param bool {@code true} si le personnage se repose
     */
    protected void setEnRepos(boolean bool) { enRepos = bool; }


    /**
     * Remet le personnage au silence.
     */
    public void resetBruyant() {
        this.bruyant = false;
    }

    /**
     * Diminue la magie de Noël.
     *
     * @param valeur la quantité à retirer
     */
    public void baisserMagie(int valeur) {
        magie -= valeur;
    }

    /**
     * Augmente la magie de Noël.
     *
     * @param valeur la quantité à ajouter
     */
    public void augmenterMagie(int valeur) {
        magie += valeur;
    }

    /**
     * Augmente la faim.
     *
     * @param valeur la quantité à ajouter
     */
    public void augmenterFaim(int valeur) {
        faim += valeur;
    }

    /**
     * Augmente la fatigue.
     *
     * @param valeur la quantité à ajouter
     */
    public void augmenterFatigue(int valeur) {
        fatigue += valeur;
    }

    /**
     * Diminue la faim, sans descendre sous 0.
     *
     * @param valeur la quantité à retirer
     */
    public void diminuerFaim(int valeur){
        faim = Math.max(0, faim - valeur);
    }

    /**
     * Diminue la fatigue, sans descendre sous 0.
     *
     * @param valeur la quantité à retirer
     */
    public void diminuerFatigue(int valeur){
        fatigue = Math.max(0, fatigue - valeur);
    }

    /**
     * Fait réagir le personnage à une farce.
     */
    public abstract void percevoirFarce();

    public String toString() {
        return Couleur.ANSI_BLUE + this.getClass().getSimpleName() + Couleur.ANSI_CYAN + " (" + this.id + ")" + Couleur.ANSI_RESET;
    }
}