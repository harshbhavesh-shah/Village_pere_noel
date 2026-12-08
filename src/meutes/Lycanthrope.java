package meutes;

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
    public int getFacteurImpetuosite() { return facteurImpetuosite; }
    public Meute getMeute() { return meute; }
    public Meute setMeute(Meute m) { this.meute = m;}
    public Forme getForme() { return forme; }
    public boolean estSolitaire() { return meute == null; }

    public void afficherCarac(){
        system.out.println("Nom : " + nom);
        system.out.println("Sexe : " + sex);
        system.out.println("Age : " + categorieAge);
        system.out.println("Force : " + force);
        system.out.println("Facteur de domination : " + facteurDomination);
        system.out.println("Rang : " + rang);
        system.out.println("Facteur d'impetuosité : " + facteurImpetuosite);
        system.out.println("Forme : " + forme);
        if (meute == null){
            system.out.println("Solitaire : " + nom);
        } else {
            system.out.println("Meute : " + meute);
        }
    }

    public void hurler() {
        // TO-DO
    }

    public void entendreHurler() {
        // TO-DO
    }

    public void seSeparerMeute() {
        setMeute(null);
        system.out.println(nom + " se sépare de " + meute);
    }

    public void seTransforme() {
        if (this.forme == Loup){
            this.forme = forme.HUMAIN;
        } else {
            this.forme = forme.LOUP;
        }
    }
}