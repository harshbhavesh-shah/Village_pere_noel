package batiments;

import personnages.Personnage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public abstract class Batiment {
    protected int superficie, capacite;
    protected Proprete degreProprete;
    protected List<Personnage> personnages = new ArrayList<>();
    protected Class<? extends Personnage> categorieAutorise = null;
    protected Class<? extends Personnage>[] typesAutorise;

    public Batiment(int superficie, int capacite, Proprete degreProprete) {
        this.superficie = superficie;
        this.capacite = capacite;
        this.degreProprete = degreProprete;
    }

    public Proprete getDegreProprete() {
        return degreProprete;
    }

    public void setDegreProprete(Proprete degreProprete) {
        this.degreProprete = degreProprete;
    }

    public int getSuperficie() {
        return superficie;
    }

    public int getCapacite() {
        return capacite;
    }

    public List<Personnage> getPersonnages() {
        return personnages;
    }

    public Class<? extends Personnage>[] getTypesAutorise() {
        return typesAutorise;
    }

    public void setTypesAutorise(Class<? extends Personnage>[] typesAutorise) {
        this.typesAutorise = typesAutorise;
    }

    public Class<? extends Personnage> getCategorieAutorise() {
        return categorieAutorise;
    }

    public void setCategorieAutorise(Class<? extends Personnage> categorieAutorise) {
        this.categorieAutorise = categorieAutorise;
    }

    public void augmenterSalete() {
        degreProprete = degreProprete.salir();
    }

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
    public boolean peutAccueillir(Personnage p) {
        if (personnages.contains(p)) return false;
        if (personnages.size() >= capacite) return false;
        if (categorieAutorise == null || !categorieAutorise.isInstance(p)) return false;
        if (typesAutorise == null || typesAutorise.length == 0) return false;
        for (Class<? extends Personnage> type : typesAutorise) {
            if (type.isInstance(p)) return true;
        }
        return false;
    }

    // Logique des règles des batiment séparée de l'ajout d'un personnage au batiment (rejoindre())
        public boolean rejoindre(Personnage p) {
            if (!peutAccueillir(p)) return false;
            personnages.add(p);
            p.setBatiment(this);
            return true;
        }

    // Pour l'instant ne retire qu'une victime humanoide devoré du batiment, mais reste
    // générique à tous les personnages.
    public void retirerPersonnage(Personnage p) {
        if (personnages.remove(p) && p.getBatiment() == this) {
            p.setBatiment(null);
        }
    }

    public abstract void executerActivites() ;
}
