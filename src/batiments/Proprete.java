package batiments;

public enum Proprete {
    terrible, mauvais, correct, bon, excellent;

    /** Augmente la propreté d'un niveau (reste à "excellent" si déjà au maximum). */
    public Proprete nettoyer() {
        Proprete[] v = values();
        return v[Math.min(ordinal() + 1, v.length - 1)];
    }

    /** Diminue la propreté d'un niveau (reste à "terrible" si déjà au minimum). */
    public Proprete salir() {
        Proprete[] v = values();
        return v[Math.max(ordinal() - 1, 0)];
    }
}