package meutes;

import java.util.List;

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

    public String getNom() {
        return nom;
    }

    public Sexe getSexe() {
        return sexe;
    }

    public CategorieAge getCategorieAge() {
        return categorieAge;
    }

    public void setCategorieAge(CategorieAge c) {
        this.categorieAge = c;
    }

    public int getForce() {
        return force;
    }

    public int getFacteurDomination() {
        return facteurDomination;
    }

    public Rang getRang() {
        return rang;
    }

    public int getFacteurImpetuosite() {
        return facteurImpetuosite;
    }

    public Meute getMeute() {
        return meute;
    }

    public void setMeute(Meute m) {
        this.meute = m;
    }

    public Forme getForme() {
        return forme;
    }

    public boolean estSolitaire() {
        return meute == null;
    }

    public void augmenterDomination() {
        facteurDomination++;
    } // a adapté après avoir fait la meute

    public void baisserDomination() {
        facteurDomination--;
    } // a adapté après avoir fait la meute

    public void setRang(Rang rang) {
        this.rang = rang;
    }

    public void echangerRang(Lycanthrope autre) {
        Rang temp = this.rang;
        this.rang = autre.rang;
        autre.rang = temp;
    }

    public void afficherCarac() {
        System.out.println("Nom : " + nom);
        System.out.println("Sexe : " + sexe);
        System.out.println("Age : " + categorieAge);
        System.out.println("Force : " + force);
        System.out.println("Facteur de domination : " + facteurDomination);
        System.out.println("Rang : " + rang);
        System.out.println("Facteur d'impetuosité : " + facteurImpetuosite);
        System.out.println("Forme : " + forme);
        if (meute == null) {
            System.out.println("Solitaire : " + nom);
        } else {
            System.out.println("Meute : " + meute);
        }
    }

    public int getNiveau() {
        int bonusRang = 0;
        if (rang != null) { // rang solitaire = null
            bonusRang = Rang.values().length - 1 - rang.ordinal();
        }
        return force + facteurDomination + categorieAge.getBonusNiveau() + bonusRang;
    }

    public void hurler(TypeHurlement type, Lycanthrope cible, List<Lycanthrope> tous, boolean reponse) {
        if (forme != Forme.LOUP) {
            return; // un humain ne hurle pas
        }
        Hurlement hurlement = new Hurlement(type, this, cible, reponse);
        hurlement.caracHurlement();
        for (Lycanthrope l : tous) {
            if (l != this) {
                l.entendreHurler(hurlement, tous);
            }
        }
    }

    public void entendreHurler(Hurlement hurlement, List<Lycanthrope> tous) {
        if (forme != Forme.LOUP) {
            return; // un humain n'entend pas
        }
        Lycanthrope hurleur = hurlement.getHurleur();

        switch (hurlement.getType()) {
            case APPEL:
                if (hurlement.getReponce()) {
                    break;
                }
                boolean memeMeute = meute != null && meute == hurleur.getMeute();
                if (memeMeute || (meute != null && Math.random() < 0.3)) {
                    hurler(TypeHurlement.APPEL, null, tous, true);
                }
                break;

            case DOMINATION:
                if (hurlement.getCible() == this) {
                    boolean soumis = hurleur.getNiveau() > getNiveau() || rang == Rang.OMEGA;
                    hurler(soumis ? TypeHurlement.SOUMISSION : TypeHurlement.AGRESSIVITE, hurleur, tous, true);
                }
                break;

            case SOUMISSION:
                if (hurlement.getCible() == this) {
                    augmenterDomination();
                    hurleur.baisserDomination();
                    if (meute != null && meute == hurleur.getMeute()) {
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

    public void seSeparerMeute() {
        System.out.println(nom + " se sépare de " + meute);
        setMeute(null);
        rang = null;
    }

    public void seTransforme() {
        if (this.forme == Forme.LOUP) {
            this.forme = Forme.HUMAIN;
        } else {
            this.forme = Forme.LOUP;
        }
    }
}