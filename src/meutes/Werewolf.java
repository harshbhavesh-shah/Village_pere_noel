package meutes;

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
    // Niveau a faire

   // lycanthrope solo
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

    public void transform() {
        if (this.form == form.LOUP){
            this.form = form.HUMAIN;
        } else {
            this.form = form.LOUP;
        }
    }
}