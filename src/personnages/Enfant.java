package personnages;

public class Enfant extends Humanoide implements SeDivertir{
    public Enfant(String nom, String sexe, int age) {
        super(nom, sexe, age, 0, 0, 10);
    }

    @Override
    public void augmenterMagie(int delta) {
        super.augmenterMagie(delta * 2);
    }

    @Override
    public void seDivertir() {
        seMettreEnActivite();
        setTravail(false);
        augmenterMagie(2);
        System.out.println(getNom() + " se divertit.");
    }

    @Override
    public void seDeplacer() {
        super.seDeplacer();
        seDivertir();
    }
}