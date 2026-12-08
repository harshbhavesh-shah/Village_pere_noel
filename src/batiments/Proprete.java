package batiments;

public enum Proprete {
    terrible, mauvais, correct, bon, excellent;

    /**
     * Augmente la propreté d'un niveau (reste à "excellent" si déjà au maximum).
     *
     * @return le niveau de propreté supérieur
     */
    public Proprete nettoyer() {
        Proprete[] v = values();
        return v[Math.min(ordinal() + 1, v.length - 1)];
    }

    /**
     * Diminue la propreté d'un niveau (reste à "terrible" si déjà au minimum).
     *
     * @return le niveau de propreté inférieur
     */
    public Proprete salir() {
        Proprete[] v = values();
        return v[Math.max(ordinal() - 1, 0)];
    }
}