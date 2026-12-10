package nourritures;

public enum Food {
    BISCUITS(3),
    CHOCOLATSCHAUD(5),
    GUIMAUVES(2),
    GRUAU(2),
    FRIANDISE(2);

    private final int nutrition;

    /**
     * Définit une nourriture.
     *
     * @param nutrition la valeur nutritive
     */
    Food(int nutrition) {
        this.nutrition = nutrition;
    }

    /**
     * Donne la valeur nutritive de la nourriture.
     *
     * @return la valeur nutritive
     */
    public int getNutrition() {
        return this.nutrition;
    }
}