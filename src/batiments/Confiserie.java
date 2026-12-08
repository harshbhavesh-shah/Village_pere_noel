package batiments;

import personnages.Personnage;
import nourritures.Nourritures;

import java.util.List;
import java.util.Random;

public class Confiserie extends Batiment{

    private Reserve reserve;
    private static final Random RANDOM = new Random();
    
    /**
     * Construit une confiserie sans réserve associée.
     *
     * @param superficie la superficie du bâtiment
     * @param capacite le nombre maximal de personnages accueillis
     */
    public Confiserie(int superficie, int capacite) {
    super(superficie, capacite, Proprete.bon);
}

    /**
     * Construit une confiserie approvisionnée par une réserve.
     *
     * @param superficie la superficie du bâtiment
     * @param capacite le nombre maximal de personnages accueillis
     * @param reserve la réserve de nourriture utilisée
     */
    public Confiserie(int superficie, int capacite, Reserve reserve) {
        super(superficie, capacite, Proprete.bon);
        this.reserve = reserve;
    }

    /**
     * Donne la réserve qui approvisionne la confiserie.
     *
     * @return la réserve, ou {@code null} s'il n'y en a pas
     */
    public Reserve getReserve() {
        return reserve;
    }

    /**
     * Modifie la réserve qui approvisionne la confiserie.
     *
     * @param reserve la nouvelle réserve
     */
    public void setReserve(Reserve reserve) {
        this.reserve = reserve;
    }

    /**
     * Choisit au hasard une nourriture dans la réserve.
     *
     * @return la nourriture choisie, ou {@code null} si la réserve est vide
     */
    private Nourritures choisirNourriture() {
        List<Nourritures> stock = reserve.getStockDeNourriture();
        if (stock.isEmpty()) {
            return null;
        }
        return stock.get(RANDOM.nextInt(stock.size()));
    }

    /**
     * Nourrit les occupants qui ont faim avec la nourriture de la réserve.
     */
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
