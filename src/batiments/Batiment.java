package batiments;

import _systeme.Couleur;
import personnages.Personnage;

import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public abstract class Batiment {
    protected int area, capacity;
    protected Proprete cleanliness;
    protected List<Personnage> characters = new ArrayList<>();
    protected Class<? extends Personnage> allowedCategory = null;
    protected Class<? extends Personnage>[] allowedTypes;

    private static int DEFAULT_ID = 0;
    protected final int id;

    /**
     * Construit un bâtiment sans occupant.
     *
     * @param area la superficie du bâtiment
     * @param capacity le nombre maximal de personnages accueillis
     * @param cleanliness le degré de propreté initial
     */
    public Batiment(int area, int capacity, Proprete cleanliness) {
        this.area = area;
        this.capacity = capacity;
        this.cleanliness = cleanliness;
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
    public Proprete getCleanliness() {
        return cleanliness;
    }

    /**
     * Modifie le degré de propreté du bâtiment.
     *
     * @param cleanliness le nouveau degré de propreté
     */
    public void setCleanliness(Proprete cleanliness) {
        this.cleanliness = cleanliness;
    }

    /**
     * Donne la superficie du bâtiment.
     *
     * @return la superficie
     */
    public int getArea() {
        return area;
    }

    /**
     * Donne la capacité d'accueil du bâtiment.
     *
     * @return le nombre maximal de personnages accueillis
     */
    public int getCapacity() {
        return capacity;
    }

    /**
     * Donne les personnages présents dans le bâtiment.
     *
     * @return la liste des occupants
     */
    public List<Personnage> getCharacters() {
        return characters;
    }

    /**
     * Donne les types de personnages autorisés à entrer.
     *
     * @return les types autorisés, ou {@code null} s'il n'y a pas de restriction de type
     */
    public Class<? extends Personnage>[] getAllowedTypes() {
        return allowedTypes;
    }

    /**
     * Modifie les types de personnages autorisés à entrer.
     *
     * @param allowedTypes les types autorisés
     */
    public void setAllowedTypes(Class<? extends Personnage>[] allowedTypes) {
        this.allowedTypes = allowedTypes;
    }

    /**
     * Donne la catégorie de personnages autorisée à entrer.
     *
     * @return la catégorie autorisée, ou {@code null} s'il n'y a pas de restriction de catégorie
     */
    public Class<? extends Personnage> getAllowedCategory() {
        return allowedCategory;
    }

    /**
     * Modifie la catégorie de personnages autorisée à entrer.
     *
     * @param allowedCategory la catégorie autorisée
     */
    public void setAllowedCategory(Class<? extends Personnage> allowedCategory) {
        this.allowedCategory = allowedCategory;
    }

    /**
     * Salit le bâtiment d'un niveau.
     */
    public void makeDirtier() {
        cleanliness = cleanliness.dirty();
    }

    /**
     * Nettoie le bâtiment d'un niveau s'il est vide et pas déjà excellent.
     *
     * @return {@code true} si le bâtiment a été nettoyé, {@code false} sinon
     */
    public boolean getCleaned() {
        // Un batiment doit permettre : de donner la possibilité d’être entretenu
        // lorsqu’il est sale et vide
        if (!characters.isEmpty() || cleanliness == Proprete.excellent) return false;
        cleanliness = cleanliness.clean();
        return true;
    }

    //TODO : verifier que toutes les règles et conditions d'ajout des personnages aux batiments
    // sont cohérentes et respectées.
    //Les sous-classes peuvent ajouter leurs propres règles en redéfinissant (override) canAccept.
    /**
     * Vérifie si un personnage a le droit d'entrer, sans l'ajouter.
     *
     * @param p le personnage à vérifier
     * @return {@code true} s'il n'est pas déjà présent, qu'il reste de la place et qu'il respecte les restrictions de catégorie et de type définies
     */
    public boolean canAccept(Personnage p) {
        if (characters.contains(p)) return false;
        if (characters.size() >= capacity) return false;
        // Une restriction non définie ne bloque personne.
        if (allowedCategory != null && !allowedCategory.isInstance(p)) return false;
        if (allowedTypes == null || allowedTypes.length == 0) return true;
        for (Class<? extends Personnage> type : allowedTypes) {
            if (type.isInstance(p)) return true;
        }
        return false;
    }

    // Logique des règles des batiment séparée de l'ajout d'un personnage au building (join())
    /**
     * Fait entrer un personnage dans le bâtiment s'il y est autorisé.
     *
     * @param p le personnage qui veut entrer
     * @return {@code true} s'il a été ajouté, {@code false} sinon
     */
    public boolean join(Personnage p) {
        if (!canAccept(p)) {
            System.err.println("Erreur: " + p + " ne peut rejoindre " + this);
            return false;
        }
        characters.add(p);
        p.setBuilding(this);
        return true;
    }

    // Pour l'instant ne retire qu'une victime humanoide devoré du batiment, mais reste
    // générique à tous les personnages.
    /**
     * Retire un personnage du bâtiment, sans effet s'il n'y est pas.
     *
     * @param p le personnage à retirer
     */
    public void removeCharacter(Personnage p) {
        if (characters.remove(p) && p.getBuilding() == this) {
            p.setBuilding(null);
        }
    }

    /**
     * Fait réaliser aux occupants les activités propres au bâtiment.
     */
    public abstract void runActivities() ;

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
        sb.append(String.format("\n    Capacité : %d/%d", this.getCharacters().size(), this.getCapacity()));
        sb.append("\n    Propreté : ");
        sb.append(this.getCleanliness());
        sb.append("\n--Personnage présents");
        int i = 0;
        for(Personnage p : this.getCharacters()){
            sb.append(String.format("\n    %d) %s (%s, %d ans, %s) - Fatigue = %d - Faim = %d - Magie = %d",i, p, p.getName(), p.getAge(), p.getSex(), p.getFatigue(), p.getHunger(), p.getMagic()));
            i++;
        }
        return sb.toString();
    }
}
