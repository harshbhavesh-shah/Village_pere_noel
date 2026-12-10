package personnages;

public enum Pranks {
    laitMagique("le lait devient magique !"),
    soupeBas("une soupe de chaussettes est servie !"),
    papierRouler("tout est recouvert de papier toilette !"),
    yeuxRemuant("les yeux des portraits se mettent à remuer !");

    private final String description;

    /**
     * Définit une farce.
     *
     * @param description le texte affiché quand la farce est faite
     */
    Pranks(String description) {
        this.description = description;
    }

    /**
     * Donne la description de la farce.
     *
     * @return la description
     */
    public String getDescription() {
        return description;
    }
}
