package meutes;

enum AgeCategory {
    JEUNE(0), ADULTE(10), VIEUX(5);

    private final int levelBonus;

    AgeCategory(int levelBonus) {
        this.levelBonus = levelBonus;
    }

    public int getLevelBonus() {
        return levelBonus;
    }
}