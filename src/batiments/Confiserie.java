package batiments;

import personnages.Personnage;
import nourritures.Nourritures;

import java.util.List;
import java.util.Random;

public class Confiserie extends Batiment{

    private Reserve reserve;
    private static final Random RANDOM = new Random();
    
    public Confiserie(int superficie, int capacite) {
    super(superficie, capacite, Proprete.bon);
}
    public Confiserie(int superficie, int capacite, Reserve reserve) {
        super(superficie, capacite, Proprete.bon);
        this.reserve = reserve;
    }

    public Reserve getReserve() {
        return reserve;
    }

    public void setReserve(Reserve reserve) {
        this.reserve = reserve;
    }
    private Nourritures choisirNourriture() {
        List<Nourritures> stock = reserve.getStockDeNourriture();
        if (stock.isEmpty()) {
            return null;
        }
        return stock.get(RANDOM.nextInt(stock.size()));
    }

    @Override
    public void executerActivites() {
        for (Personnage personnage : getPersonnages()) {
            if (reserve == null) {
                continue;
            }
            if (personnage.getFaim() <= 0) {
                continue;
            }
            Nourritures nourriture = choisirNourriture();
            if (nourriture == null) {
                System.out.println(personnage.getNom() + " : la réserve est vide, rien à manger !");
            } else {
                reserve.removeNourriture(nourriture);
                personnage.seRestaurer(nourriture);
            }
        }
    }
    
}
