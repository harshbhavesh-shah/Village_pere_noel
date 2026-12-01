package personnages;

public enum Farces {
    laitMagique("le lait devient magique !"),
    soupeBas("une soupe de chaussettes est servie !"),
    papierRouler("tout est recouvert de papier toilette !"),
    yeuxRemuant("les yeux des portraits se mettent à remuer !");

    private final String description;

    Farces(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
