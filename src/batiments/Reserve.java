package batiments;

import nourritures.Nourritures;

import java.util.ArrayList;
import java.util.List;

public class Reserve extends Batiment{
    private final List<Nourritures> stockDeNourriture;
    private final int capaciteStockage;

    /**
     * Construit une réserve de nourriture vide.
     *
     * @param superficie la superficie du bâtiment
     * @param capaciteStockage le nombre maximal de nourritures stockées
     */
    public Reserve(int superficie, int capaciteStockage) {
        super(superficie, 0, Proprete.bon);
        stockDeNourriture = new ArrayList<>();
        this.capaciteStockage = capaciteStockage;
    }

    /**
     * Ajoute une nourriture au stock s'il reste de la place.
     *
     * @param nourriture la nourriture à ajouter
     */
    public void addNourriture(Nourritures nourriture){
        if (stockDeNourriture.size() < capaciteStockage) stockDeNourriture.add(nourriture);
    }

    /**
     * Ajoute plusieurs unités d'une nourriture, dans la limite du stockage.
     *
     * @param nourriture la nourriture à ajouter
     * @param valeur le nombre d'unités
     */
    public void augmenterReserve(Nourritures nourriture, int valeur) {
        for (int i = 0; i < valeur; i++) {
            addNourriture(nourriture);
        }
    }

    /**
     * Retire une unité d'une nourriture, sans effet si elle est absente.
     *
     * @param nourriture la nourriture à retirer
     */
    public void removeNourriture(Nourritures nourriture){
        stockDeNourriture.remove(nourriture);
    }

    /**
     * Donne le contenu de la réserve.
     *
     * @return la liste des nourritures stockées
     */
    public List<Nourritures> getStockDeNourriture(){
        return stockDeNourriture;
    }

    /**
     * Ne fait rien : la réserve n'a pas d'activité.
     */
    @Override
    public void executerActivites() {

    }
}
