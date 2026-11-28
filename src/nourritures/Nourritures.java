package nourritures;

public enum Nourritures {
    BISCUITS(3),
    CHOCOLATSCHAUD(5),
    GUIMAUVES(2),
    GRUAU(2),
    FRIANDISE(2);

    private final int nutrition;

    Nourritures(int nutrition) {
        this.nutrition = nutrition;
    }

    public int getNutrition() {
        return this.nutrition;
    }
}