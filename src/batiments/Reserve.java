package batiments;

import nourritures.Nourritures;

import java.util.ArrayList;
import java.util.List;

public class Reserve extends Batiment{
    private final List<Nourritures> stockDeNourriture;
    private final int capaciteStockage;

    public Reserve(int superficie, int capaciteStockage) {
        super(superficie, 0, Proprete.bon);
        stockDeNourriture = new ArrayList<>();
        this.capaciteStockage = capaciteStockage;
    }

    public void addNourriture(Nourritures nourriture){
        if (stockDeNourriture.size() < capaciteStockage) stockDeNourriture.add(nourriture);
    }

    public void augmenterReserve(Nourritures nourriture, int valeur) {
        for (int i = 0; i < valeur; i++) {
            addNourriture(nourriture);
        }
    }

    public void removeNourriture(Nourritures nourriture){
        stockDeNourriture.remove(nourriture);
    }

    public List<Nourritures> getStockDeNourriture(){
        return stockDeNourriture;
    }

    @Override
    public void executerActivites() {

    }
}
