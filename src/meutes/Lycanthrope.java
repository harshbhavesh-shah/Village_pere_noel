package meutes;

import java.util.List;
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

    public String getName() {
        return name;
    }

    public Sexe getSex() {
        return sex;
    }

    public CategorieAge getAgeCategory() {
        return ageCategory;
    }

    public void setAgeCategory(CategorieAge c) {
        this.ageCategory = c;
    }

    public int getForce() {
        return force;
    }

    public int getDominanceFactor() {
        return dominanceFactor;
    }

    public Rang getRank() {
        return rank;
    }

    public int getImpetuosityFactor() {
        return impetuosityFactor;
    }

    public Meute getPack() {
        return pack;
    }

    public void setPack(Meute m) {
        this.pack = m;
    }

    public Forme getForm() {
        return form;
    }

    public boolean isLoner() {
        return pack == null;
    }

    public void augmenterDomination() {
        dominanceFactor++;
    } // a adapté après avoir fait la meute

    public void baisserDomination() {
        dominanceFactor--;
    } // a adapté après avoir fait la meute

    public void setRang(Rang rank) {
        this.rank = rank;
    }

    public void echangerRang(Lycanthrope autre) {
        Rang temp = this.rank;
        this.rank = autre.rank;
        autre.rank = temp;
    }

    public void displayStats() {
        System.out.println("Nom : " + name);
        System.out.println("Sexe : " + sex);
        System.out.println("Age : " + ageCategory);
        System.out.println("Force : " + force);
        System.out.println("Facteur de domination : " + dominanceFactor);
        System.out.println("Rang : " + rank);
        System.out.println("Facteur d'impetuosité : " + impetuosityFactor);
        System.out.println("Forme : " + form);
        if (pack == null) {
            System.out.println("Solitaire : " + name);
        } else {
            System.out.println("Meute : " + pack);
        }
    }

    public int getNiveau() {
        int bonusRang = 0;
        if (rank != null) { // rang solitaire = null
            bonusRang = Rang.values().length - 1 - rank.ordinal();
        }
        return force + dominanceFactor + ageCategory.getBonusNiveau() + bonusRang;
    }

    public void howl(TypeHurlement type, Lycanthrope target, List<Lycanthrope> tous, boolean reponse) {
        if (form != Forme.LOUP) {
            return; // un humain ne hurle pas
        }
        Hurlement hurlement = new Hurlement(type, this, target, reponse);
        hurlement.caracHurlement();
        for (Lycanthrope l : tous) {
            if (l != this) {
                l.hearHowl(hurlement, tous);
            }
        }
    }

    public void hearHowl(Hurlement hurlement, List<Lycanthrope> tous) {
        if (form != Forme.LOUP) {
            return; // un humain n'entend pas
        }
        Lycanthrope hurleur = hurlement.getHurleur();

        switch (hurlement.getType()) {
            case APPEL:
                if (hurlement.getReponce()) {
                    break;
                }
                boolean memeMeute = pack != null && pack == hurleur.getPack();
                if (memeMeute || (pack != null && Math.random() < 0.3)) {
                    howl(TypeHurlement.APPEL, null, tous, true);
                }
                break;

            case DOMINATION:
                if (hurlement.getCible() == this) {
                    boolean soumis = hurleur.getNiveau() > getNiveau() || rank == Rang.OMEGA;
                    howl(soumis ? TypeHurlement.SOUMISSION : TypeHurlement.AGRESSIVITE, hurleur, tous, true);
                }
                break;

            case SOUMISSION:
                if (hurlement.getCible() == this) {
                    augmenterDomination();
                    hurleur.baisserDomination();
                    if (pack != null && pack == hurleur.getPack()) {
                        echangerRang(hurleur);
                    }
                }
                break;
            case AGRESSIVITE:
                if (hurlement.getCible() == this) {
                    baisserDomination();
                    hurleur.augmenterDomination();
                }
                break;
        }
    }

    public void leavePack() {
        System.out.println(name + " se sépare de " + pack);
        setPack(null);
        rank = null;
    }
    //TODO: a faire ou verifier que seSeparereMeute() correspond au meme comportement...
    public void devenirSolitaire() {
    }

    public void transform() {
        if (this.form == Forme.LOUP) {
            this.form = Forme.HUMAIN;
        } else {
            this.form = Forme.LOUP;
        }
    }
    //TODO: a faire ou verifier que transform() correspond au meme comportement...
    public boolean transformationEnHumain(Random random) {}

    public boolean estMale(){
        return this.sex == Sexe.MALE;
    }

    public boolean estFemelle(){
        return this.sex == Sexe.FEMELLE;
    }

    public boolean estAdulte(){
        return this.ageCategory == CategorieAge.ADULTE;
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