package meutes;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public final class CoupleAlpha {
    private final Lycanthrope male;
    private final Lycanthrope femelle;

    public CoupleAlpha(Lycanthrope male, Lycanthrope femelle) {
        if (!male.estMale() || femelle.estMale())
            throw new IllegalArgumentException("Le couple doit être un mâle et une femelle");
        if (!male.estAdulte() || !femelle.estAdulte())
            throw new IllegalArgumentException("Les deux doivent être adultes");
        this.male = male;
        this.femelle = femelle;
    }

    public Lycanthrope getMale()    {
        return male;
    }

    public Lycanthrope getFemelle() {
        return femelle;
    }

    //TODO method betadejaPresent() ou generique estRangPresent() is better...??
    public List<Lycanthrope> reproduire(boolean saisonDesAmours, boolean estRangPresent) {
        if (!saisonDesAmours) return List.of();
        Random random = new Random();
        //"Une portée compte d’un à sept « jeunes » lycanthropes γ
        // (ou β s’il n’y a pas déjà dans la meute)
        int taille = 1 + random.nextInt(7);
        Rang rangJeunes = estRangPresent ? Rang.GAMMA : Rang.BETA;
        // create 'taille' young lycanthropes with that rank ...???
        List<Lycanthrope> nouvelleMeute = new ArrayList<>();
        for (int i = 0; i < taille ; ++i) {
            //TODO define arguments randomly?? define or see how...
//            Lycanthrope newl(String nom, Sexe sexe, CategorieAge.JEUNE, int force, int facteurImpetuosite);
            //EXAMPLE FOR NOW... TO CHANGE...
            Lycanthrope newL = new Lycanthrope("John", Sexe.MALE, CategorieAge.JEUNE, 10, 4);
            newL.setRang(rangJeunes);
            nouvelleMeute.add(newL);
        }
        return nouvelleMeute;
    }
}