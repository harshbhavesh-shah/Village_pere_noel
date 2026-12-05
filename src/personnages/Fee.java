package personnages;

public class Fee extends Humanoide implements EtreFantastique, Travailler{

    public Fee(String nom, String sexe, int age) {
        super(nom, sexe, age, 0, 0, 10);
    }

    @Override
    public void travailler() {
        executerTravail();
    }

    @Override
    public void etreFantastique() {
        seMettreEnActivite();
        setTravail(false);
        augmenterMagie(2);
    }
}
