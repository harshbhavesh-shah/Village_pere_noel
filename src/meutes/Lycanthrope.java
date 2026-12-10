package meutes;

import java.util.Random;

class Lycanthrope {
    private final String nom;
    private final Sexe sexe;
    private CategorieAge categorieAge;
    private int force;
    private int facteurDomination;
    private Rang rang;
    private int facteurImpetuosite;
    private Meute meute;
    private Forme forme = Forme.LOUP;
    // Niveau a faire

   // lycanthrope solo
    public Lycanthrope(String nom, Sexe sexe, CategorieAge categorieAge, int force, int facteurImpetuosite) {
        this.nom = nom;
        this.sexe = sexe;
        this.categorieAge = categorieAge;
        this.force = force;
        this.facteurImpetuosite = facteurImpetuosite;
    }

    public String getNom() { return nom; }
    public Sexe getSexe() { return sexe; }
    public CategorieAge getCategorieAge() { return categorieAge; }
    public void setCategorieAge(CategorieAge c) { this.categorieAge = c; }
    public int getForce() { return force; }
    public int getFacteurDomination() { return facteurDomination; }
    public Rang getRang() { return rang; }
    public void setRang(Rang rang) { this.rang = rang; }
    public int getFacteurImpetuosite() { return facteurImpetuosite; }
    public Meute getMeute() { return meute; }
    public void setMeute(Meute m) { this.meute = m;}
    public Forme getForme() { return forme; }
    public boolean estSolitaire() { return meute == null; }

    public void afficherCarac(){
        System.out.println("Nom : " + nom);
        System.out.println("Sexe : " + sexe);
        System.out.println("Age : " + categorieAge);
        System.out.println("Force : " + force);
        System.out.println("Facteur de domination : " + facteurDomination);
        System.out.println("Rang : " + rang);
        System.out.println("Facteur d'impetuosité : " + facteurImpetuosite);
        System.out.println("Forme : " + forme);
        if (meute == null){
            System.out.println("Solitaire : " + nom);
        } else {
            System.out.println("Meute : " + meute);
        }
    }

    public void hurler() {
        // TO-DO
    }

    public void entendreHurler() {
        // TO-DO
    }

    public void seSeparerMeute() {
        System.out.println(nom + " se sépare de " + meute);
        setMeute(null);
    }
    //TODO: a faire ou verifier que seSeparereMeute() correspond au meme comportement...
    public void devenirSolitaire() {
    }

    public void seTransforme() {
        if (this.forme == forme.LOUP){
            this.forme = forme.HUMAIN;
        } else {
            this.forme = forme.LOUP;
        }
    }
    //TODO: a faire ou verifier que seTransforme() correspond au meme comportement...
    public boolean transformationEnHumain(Random random) {}

    public boolean estMale(){
        return this.sexe == Sexe.MALE;
    }

    public boolean estFemelle(){
        return this.sexe == Sexe.FEMELLE;
    }

    public boolean estAdulte(){
        return this.categorieAge == CategorieAge.ADULTE;
    }

    public boolean aEchoueDefi() {
        //TODO
    }

//    TODO peut-etre selon ennonce du sujet...:
//    public dominer(autreL), decroitreRang(), declarerOmega(), afficher()...
//    DefierMaleAlpha definir methode ici ou ailleurs?
//    public boolean defierMaleAlpha(challenger) {
//          constituerCouple(challenger); //une fois le challenger  gagne...
//    }


}