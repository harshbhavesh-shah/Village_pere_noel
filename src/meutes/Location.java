package meutes;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Lieu de la colonie : accueille des lycanthropes dans la limite de sa capacité. */
//Éventuellement à rassembler avec enclosures... temporaire
public final class Location {

    private final String nom;
    private final int capacite;
    private final List<Werewolf> presents = new ArrayList<>();

    public Location(String nom, int capacite) {
        this.nom = nom;
        this.capacite = capacite;
    }

    /** Vrai si le lycanthrope n'est pas déjà là et s'il reste de la place. */
    public boolean peutAccueillir(Werewolf l) {
        return !presents.contains(l) && presents.size() < capacite;
    }

    /** Fait entrer un lycanthrope.
     * @return false s'il est refusé */
    public boolean rejoindre(Werewolf l) {
        if (!peutAccueillir(l)) return false;
        presents.add(l);
        return true;
    }

    public void retirerPersonnage(Werewolf l) {
        presents.remove(l);
    }

    public List<Werewolf> getPresents() {
        return Collections.unmodifiableList(presents);
    }

    @Override
    public String toString() {
        return nom;
    }
}

