package batiments;

import _systeme.Couleur;
import personnages.Personnage;

import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public abstract class Batiment {
    protected int superficie, capacite;
    protected Proprete degreProprete;
    protected List<Personnage> personnages = new ArrayList<>();
    protected Class<? extends Personnage> categorieAutorise = null;
    protected Class<? extends Personnage>[] typesAutorise;

    private static int DEFAULT_ID = 0;
    protected final int id;

    /**
     * Construit un bâtiment sans occupant.
     *
     * @param superficie la superficie du bâtiment
     * @param capacite le nombre maximal de personnages accueillis
     * @param degreProprete le degré de propreté initial
     */
    public Batiment(int superficie, int capacite, Proprete degreProprete) {
        this.superficie = superficie;
        this.capacite = capacite;
        this.degreProprete = degreProprete;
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
     * Donne le degré de propreté du bâtiment.
     *
     * @return le degré de propreté
     */
    public Proprete getDegreProprete() {
        return degreProprete;
    }

    /**
     * Modifie le degré de propreté du bâtiment.
     *
     * @param degreProprete le nouveau degré de propreté
     */
    public void setDegreProprete(Proprete degreProprete) {
        this.degreProprete = degreProprete;
    }

    /**
     * Donne la superficie du bâtiment.
     *
     * @return la superficie
     */
    public int getSuperficie() {
        return superficie;
    }

    /**
     * Donne la capacité d'accueil du bâtiment.
     *
     * @return le nombre maximal de personnages accueillis
     */
    public int getCapacite() {
        return capacite;
    }

    /**
     * Donne les personnages présents dans le bâtiment.
     *
     * @return la liste des occupants
     */
    public List<Personnage> getPersonnages() {
        return personnages;
    }

    /**
     * Donne les types de personnages autorisés à entrer.
     *
     * @return les types autorisés, ou {@code null} s'il n'y a pas de restriction de type
     */
    public Class<? extends Personnage>[] getTypesAutorise() {
        return typesAutorise;
    }

    /**
     * Modifie les types de personnages autorisés à entrer.
     *
     * @param typesAutorise les types autorisés
     */
    public void setTypesAutorise(Class<? extends Personnage>[] typesAutorise) {
        this.typesAutorise = typesAutorise;
    }

    /**
     * Donne la catégorie de personnages autorisée à entrer.
     *
     * @return la catégorie autorisée, ou {@code null} s'il n'y a pas de restriction de catégorie
     */
    public Class<? extends Personnage> getCategorieAutorise() {
        return categorieAutorise;
    }

    /**
     * Modifie la catégorie de personnages autorisée à entrer.
     *
     * @param categorieAutorise la catégorie autorisée
     */
    public void setCategorieAutorise(Class<? extends Personnage> categorieAutorise) {
        this.categorieAutorise = categorieAutorise;
    }

    /**
     * Salit le bâtiment d'un niveau.
     */
    public void augmenterSalete() {
        degreProprete = degreProprete.salir();
    }

    /**
     * Nettoie le bâtiment d'un niveau s'il est vide et pas déjà excellent.
     *
     * @return {@code true} si le bâtiment a été nettoyé, {@code false} sinon
     */
    public boolean seEntretenir() {
        // Un batiment doit permettre : de donner la possibilité d’être entretenu
        // lorsqu’il est sale et vide
        if (!personnages.isEmpty() || degreProprete == Proprete.excellent) return false;
        degreProprete = degreProprete.nettoyer();
        return true;
    }

    //TODO : verifier que toutes les règles et conditions d'ajout des personnages aux batiments
    // sont cohérentes et respectées.
    //Les sous-classes peuvent ajouter leurs propres règles en redéfinissant (override) peutAccueillir.
    /**
     * Vérifie si un personnage a le droit d'entrer, sans l'ajouter.
     *
     * @param p le personnage à vérifier
     * @return {@code true} s'il n'est pas déjà présent, qu'il reste de la place et qu'il respecte les restrictions de catégorie et de type définies
     */
    public boolean peutAccueillir(Personnage p) {
        if (personnages.contains(p)) return false;
        if (personnages.size() >= capacite) return false;
        // Une restriction non définie ne bloque personne.
        if (categorieAutorise != null && !categorieAutorise.isInstance(p)) return false;
        if (typesAutorise == null || typesAutorise.length == 0) return true;
        for (Class<? extends Personnage> type : typesAutorise) {
            if (type.isInstance(p)) return true;
        }
        return false;
    }

    // Logique des règles des batiment séparée de l'ajout d'un personnage au batiment (rejoindre())
    /**
     * Fait entrer un personnage dans le bâtiment s'il y est autorisé.
     *
     * @param p le personnage qui veut entrer
     * @return {@code true} s'il a été ajouté, {@code false} sinon
     */
    public boolean rejoindre(Personnage p) {
        if (!peutAccueillir(p)) {
            System.err.println("Erreur: " + p + " ne peut rejoindre " + this);
            return false;
        }
        personnages.add(p);
        p.setBatiment(this);
        return true;
    }

    // Pour l'instant ne retire qu'une victime humanoide devoré du batiment, mais reste
    // générique à tous les personnages.
    /**
     * Retire un personnage du bâtiment, sans effet s'il n'y est pas.
     *
     * @param p le personnage à retirer
     */
    public void retirerPersonnage(Personnage p) {
        if (personnages.remove(p) && p.getBatiment() == this) {
            p.setBatiment(null);
        }
    }

    /**
     * Fait réaliser aux occupants les activités propres au bâtiment.
     */
    public abstract void executerActivites() ;

    public String toString(){
        return Couleur.ANSI_YELLOW + this.getClass().getSimpleName() + Couleur.ANSI_WHITE + " (" + this.id + ")" + Couleur.ANSI_RESET;
    }

    /**
     * Renvoie une chaine de caractère avec les statistiques concernant le batiment : Nom, Capacité, Propreté, Liste des personnages
     *
     * @return (String) La chaine de caractère
     */
    public String getStats(){
        StringBuilder sb = new StringBuilder();
        sb.append("\nBatiment : ");
        sb.append(this);
        sb.append("\n--Propriétés");
        sb.append(String.format("\n    Capacité : %d/%d", this.getPersonnages().size(), this.getCapacite()));
        sb.append("\n    Propreté : ");
        sb.append(this.getDegreProprete());
        sb.append("\n--Personnage présents");
        int i = 0;
        for(Personnage p : this.getPersonnages()){
            sb.append(String.format("\n    %d) %s (%s, %d ans, %s) - Fatigue = %d - Faim = %d - Magie = %d",i, p, p.getNom(), p.getAge(), p.getSexe(), p.getFatigue(), p.getFaim(), p.getMagie()));
            i++;
        }
        return sb.toString();
    }
}
