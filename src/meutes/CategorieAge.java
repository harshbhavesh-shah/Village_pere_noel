package meutes;

enum CategorieAge {
    JEUNE(0), ADULTE(10), VIEUX(5);

    private final int bonusNiveau;

    CategorieAge(int bonusNiveau) { this.bonusNiveau = bonusNiveau; }

    public int getBonusNiveau() { return bonusNiveau; }
}