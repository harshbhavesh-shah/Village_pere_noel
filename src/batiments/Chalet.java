package batiments;

import personnages.Humanoide;
import personnages.Personnage;

import java.util.Arrays;

public class Chalet extends Batiment{
    private final String sexe;

    public Chalet(int superficie, int capacite, String sexe) {
        super(superficie, capacite, Proprete.bon);
        this.sexe = sexe;
    }

    public String getSexe(){
        return this.sexe;
    }

    @Override
    public boolean peutAccueillir(Personnage p) {
        if (!super.peutAccueillir(p)) return false;
        return sexe.equals(p.getSexe());     // on ajoute la condition de dortoir non mixte
    } //rejoindre() défini dans la classe mere, appel peutAccueillir() directement

    @Override
    public void executerActivites() {
        for (Personnage personnage : getPersonnages()) {
            if (personnage instanceof Humanoide) {
                personnage.seReposer();
            }
        }
    }
}
