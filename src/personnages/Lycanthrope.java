package personnages;

public class Lycanthrope extends Creature implements EtreFantastique{
    public Lycanthrope(String nom, String sexe, int age) {
        super(nom, sexe, age, 0, 0, 10);
    }

    @Override
    public void etreFantastique() {
        seMettreEnActivite();
        augmenterMagie(2);
        System.out.println(getNom() + " se transforme en être fantastique.");
    }

    @Override
    public double getDangerosite() { return 1.5; }
}

