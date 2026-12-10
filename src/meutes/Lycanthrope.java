package meutes;

import java.util.Random;

class Lycanthrope {
    private final String name;
    private final Sexe sex;
    private CategorieAge ageCategory;
    private int force;
    private int dominanceFactor;
    private Rang rank;
    private int impetuosityFactor;
    private Meute pack;
    private Forme form = Forme.LOUP;
    // Niveau a faire

   // lycanthrope solo
    public Lycanthrope(String name, Sexe sex, CategorieAge ageCategory, int force, int impetuosityFactor) {
        this.name = name;
        this.sex = sex;
        this.ageCategory = ageCategory;
        this.force = force;
        this.impetuosityFactor = impetuosityFactor;
    }

    public String getName() { return name; }
    public Sexe getSex() { return sex; }
    public CategorieAge getAgeCategory() { return ageCategory; }
    public void setAgeCategory(CategorieAge c) { this.ageCategory = c; }
    public int getForce() { return force; }
    public int getFacteurDomination() { return facteurDomination; }
    public Rang getRang() { return rang; }
    public void setRang(Rang rang) { this.rang = rang; }
    public int getFacteurImpetuosite() { return facteurImpetuosite; }
    public Meute getMeute() { return meute; }
    public void setMeute(Meute m) { this.meute = m;}
    public Forme getForme() { return forme; }
    public boolean estSolitaire() { return meute == null; }

    public void displayStats(){
        System.out.println("Nom : " + name);
        System.out.println("Sexe : " + sex);
        System.out.println("Age : " + ageCategory);
        System.out.println("Force : " + force);
        System.out.println("Facteur de domination : " + dominanceFactor);
        System.out.println("Rang : " + rank);
        System.out.println("Facteur d'impetuosité : " + impetuosityFactor);
        System.out.println("Forme : " + form);
        if (pack == null){
            System.out.println("Solitaire : " + name);
        } else {
            System.out.println("Meute : " + pack);
        }
    }

    public void howl() {
        // TO-DO
    }

    public void hearHowl() {
        // TO-DO
    }

    public void leavePack() {
        System.out.println(name + " se sépare de " + pack);
        setPack(null);
    }
    //TODO: a faire ou verifier que seSeparereMeute() correspond au meme comportement...
    public void devenirSolitaire() {
    }

    public void transform() {
        if (this.form == form.LOUP){
            this.form = form.HUMAIN;
        } else {
            this.form = form.LOUP;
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