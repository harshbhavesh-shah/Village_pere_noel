package meutes;

import java.util.List;
import java.util.Random;

class Werewolf {
    private final String name;
    private final Gender sex;
    private AgeCategory ageCategory;
    private int force;
    private int dominanceFactor;
    private Rank rank;
    private int impetuosityFactor;
    private Pack pack;
    private Shape form = Shape.WOLF;
    private static final double PROBA_DEPART_PAR_NIVEAU = 0.1;

    public Werewolf(String name, Gender sex, AgeCategory ageCategory, int force, int impetuosityFactor) {
        this.name = name;
        this.sex = sex;
        this.ageCategory = ageCategory;
        this.force = force;
        this.impetuosityFactor = impetuosityFactor;
    }

    public String getName() { return name; }
    public Gender getSex() { return sex; }
    public AgeCategory getAgeCategory() { return ageCategory; }
    public void setAgeCategory(AgeCategory c) { this.ageCategory = c; }
    public int getForce() { return force; }
    public int getDominanceFactor() { return dominanceFactor; }
    public Rank getRank() { return rank; }
    public void setRank(Rank rank) { this.rank = rank;}
    public int getImpetuosityFactor() { return impetuosityFactor; }
    public Pack getPack() { return pack; }
    public void setPack(Pack m) { this.pack = m;}
    public Shape getForm() { return form; }
    public boolean isLoner() { return pack == null; }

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

    public int getLevel() {
        int rankBonus = 0;
        if (rank != null) {
            rankBonus = Rank.values().length - 1 - rank.ordinal();
        }
        return force + dominanceFactor + ageCategory.getLevelBonus() + rankBonus;
    }

    public void increaseDominance() {
        dominanceFactor++;
    }

    public void decreaseDominance() {
        dominanceFactor--;
    }

    public void exchangeRank(Werewolf other) {
        Rank temp = this.rank;
        this.rank = other.rank;
        other.rank = temp;
    }

    public void howl(HowlType type, Werewolf target, List<Werewolf> all, boolean response) {
        if (form != Shape.WOLF) {
            return;
        }
        Howl howl = new Howl(type, this, target, response);
        howl.display();
        for (Werewolf werewolf : all) {
            if (werewolf != this) {
                werewolf.hearHowl(howl, all);
            }
        }
    }

    public void hearHowl(Howl howl, List<Werewolf> all) {
        if (form != Shape.WOLF) {
            return;
        }
        Werewolf howler = howl.getHowler();

        switch (howl.getType()) {
            case APPEL:
                if (howl.isResponse()) {
                    break;
                }
                boolean samePack = pack != null && pack == howler.getPack();
                if (samePack || (pack != null && Math.random() < 0.3)) {
                    howl(HowlType.APPEL, null, all, true);
                }
                break;

            case DOMINATION:
                if (howl.getTarget() == this) {
                    boolean submits = howler.getLevel() > getLevel() || rank == Rank.OMEGA;
                    howl(submits ? HowlType.SOUMISSION : HowlType.AGRESSIVITE, howler, all, true);
                }
                break;

            case SOUMISSION:
                if (howl.getTarget() == this) {
                    increaseDominance();
                    howler.decreaseDominance();
                    if (pack != null && pack == howler.getPack()) {
                        exchangeRank(howler);
                    }
                }
                break;
            case AGRESSIVITE:
                if (howl.getTarget() == this) {
                    decreaseDominance();
                    howler.increaseDominance();
                }
                break;
            case ALERTE:
                break;
        }
    }

    public void leavePack() {
        System.out.println(name + " se sépare de " + pack);
        setPack(null);
        rank = null;
    }

    private boolean failChallenge = false;   // vrai après un défi perdu contre le mâle α

    /** Vrai si ce lycanthrope a perdu un conflit pour devenir mâle α. */
    public boolean hasFailedChallenge() {
        return failChallenge;
    }

    /** Enregistre l'échec d'un défi contre le mâle α. */
    public void marquerEchecDefi() {
        this.failChallenge = true;
    }

    /** Devient solitaire : plus de rang, et l'échec du défi est oublié. */
    public void becomeLoner() {
        this.rank = null;
        this.failChallenge = false;
    }

    /** Change de forme (entre loup et humain).
     * @param random source d'aléatoire
     * @return true si le lycanthrope, devenu humain, quitte sa meute et son enclos */
    public boolean transform(Random random) {
        if (this.form == Shape.WOLF) {
            this.form = Shape.HUMAN;
            return random.nextDouble() < probabiliteDeDepart();
        }
        this.form = Shape.WOLF;     // retour à la forme de loup : il reste
        return false;
    }

    private double probabiliteDeDepart() {
        return Math.min(1.0, getLevel() * PROBA_DEPART_PAR_NIVEAU);
    }

    public boolean estMale(){
        return this.sex == Gender.MALE;
    }

    public boolean estFemelle(){
        return this.sex == Gender.FEMALE;
    }

    public boolean estAdulte(){
        return this.ageCategory == AgeCategory.ADULTE;
    }

    public void decreaseRank() { //TODO ??
    }
}
