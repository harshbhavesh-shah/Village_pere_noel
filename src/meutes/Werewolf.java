package meutes;

import java.util.List;

class Werewolf {
    private final String name;
    private final Gender sex;
    private AgeCategory ageCategory;
    private int force;
    private int dominanceFactor;
    private Rank rank;
    private int impetuosityFactor;
    private Pack pack;
    private Shape form = Shape.LOUP;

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

    public void setRank(Rank rank) {
        this.rank = rank;
    }

    public void exchangeRank(Werewolf other) {
        Rank temp = this.rank;
        this.rank = other.rank;
        other.rank = temp;
    }

    public void howl(HowlType type, Werewolf target, List<Werewolf> all, boolean response) {
        if (form != Shape.LOUP) {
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
        if (form != Shape.LOUP) {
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

    public void transform() {
        if (this.form == Shape.LOUP) {
            this.form = Shape.HUMAIN;
        } else {
            this.form = Shape.LOUP;
        }
    }
}
