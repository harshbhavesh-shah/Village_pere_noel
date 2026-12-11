package meutes;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public final class CoupleAlpha {
    private static final int PORTEE_MAX = 7;
    private static final double PART_DE_FORCE_DES_JEUNES = 0.5;   // un jeune a la moitié de la force parentale
    private static final double VARIATION_FORCE = 0.2;            // ±20 %
    private static final String[] NOM_PREFIXES = {"Baree", "Akela", "Hopper", "Ombre",
            "Lune", "Kazan", "Larka", "Aragh", "Brume", "Canim", "Faolan", "Greycub"};
    private static int compteurNaissances = 0;                    // noms uniques

    private final Werewolf male;
    private final Werewolf femelle;

    public CoupleAlpha(Werewolf male, Werewolf femelle) {
        if (!male.estMale() || !femelle.estFemelle())
            throw new IllegalArgumentException("Le couple doit être un mâle et une femelle");
        if (!male.estAdulte() || !femelle.estAdulte())
            throw new IllegalArgumentException("Les deux doivent être adultes");
        this.male = male;
        this.femelle = femelle;
    }

    public Werewolf getMale()    { return male; }
    public Werewolf getFemelle() { return femelle; }

    /** Réalise une reproduction : une portée de 1 à 7 jeunes du rang donné.
     * @param random source d'aléatoire (injectée pour pouvoir tester)
     * @param rankJeunes γ, ou β s'il n'y a pas encore de β dans la meute
     * @return les nouveaux lycanthropes */
    public List<Werewolf> seReproduire(Random random, Rank rankJeunes) {
        int taille = 1 + random.nextInt(PORTEE_MAX);
        List<Werewolf> portee = new ArrayList<>(taille);
        for (int i = 0; i < taille; i++) {
            portee.add(creerJeune(random, rankJeunes));
        }
        return portee;
    }

    /**
     * Crée un jeune lycanthrope héritant des caractéristiques de ses parents,
     * avec une légère variation aléatoire.
     * <ul>
     *   <li>Sexe : déterminé aléatoirement (50/50).</li>
     *   <li>Force : basée sur la moyenne des forces parentales, réduite selon
     *       son jeune âge et soumise à une variation de ±20 %.</li>
     *   <li>Impétuosité : héritée aléatoirement d'un parent, avec une variation de ±1.</li>
     *   <li>Nom : généré à partir d'un préfixe et d'un compteur unique.</li>
     * </ul>
     *
     * @param random générateur de nombres aléatoires
     * @param rank rank attribué au jeune lycanthrope
     * @return le jeune lycanthrope créé
     */
    private Werewolf creerJeune(Random random, Rank rank) {
        //RANG: The rule "γ, or β if the meute has none yet" depends on the meute, not on the couple.
        // The Meute work out the rank and pass a Rang
        Gender gender = random.nextBoolean() ? Gender.MALE : Gender.FEMALE;
        int forceMoyenne = (male.getForce() + femelle.getForce()) / 2;
        double facteur = 1 + (random.nextDouble() * 2 - 1) * VARIATION_FORCE;   // 0,8 à 1,2
        int force = Math.max(1, (int) Math.round(forceMoyenne * PART_DE_FORCE_DES_JEUNES * facteur));
        Werewolf parent = random.nextBoolean() ? male : femelle;
        int impetuosite = Math.max(0, parent.getImpetuosityFactor() + random.nextInt(3) - 1);   // -1, 0 ou +1

        String nom = NOM_PREFIXES[random.nextInt(NOM_PREFIXES.length)] + "-" + (++compteurNaissances);
        Werewolf jeune = new Werewolf(nom, gender, AgeCategory.JEUNE, force, impetuosite);
        jeune.setRank(rank);
        return jeune;
    }

    @Override
    public String toString() {
        return "Couple α [mâle : " + male + " | femelle : " + femelle + "]";
    }

    /** Affiche les caractéristiques du couple. */
    public void afficherCouple() {
        System.out.println(this);
    }
}