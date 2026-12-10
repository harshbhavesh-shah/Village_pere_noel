package batiments;

import nourritures.Food;

import java.util.ArrayList;
import java.util.List;

public class FoodStock extends Building {
    private final List<Food> foodStock;
    private final int storageCapacity;

    /**
     * Construit une réserve de nourriture vide.
     *
     * @param area la superficie du bâtiment
     * @param storageCapacity le nombre maximal de nourritures stockées
     */
    public FoodStock(int area, int storageCapacity) {
        super(area, 0, Cleanliness.bon);
        foodStock = new ArrayList<>();
        this.storageCapacity = storageCapacity;
    }

    /**
     * Ajoute une nourriture au stock s'il reste de la place.
     *
     * @param food la nourriture à ajouter
     */
    public void addFood(Food food){
        if (foodStock.size() < storageCapacity) foodStock.add(food);
    }

    /**
     * Ajoute plusieurs unités d'une nourriture, dans la limite du stockage.
     *
     * @param food la nourriture à ajouter
     * @param amount le nombre d'unités
     */
    public void increaseStock(Food food, int amount) {
        for (int i = 0; i < amount; i++) {
            addFood(food);
        }
    }

    /**
     * Retire une unité d'une nourriture, sans effet si elle est absente.
     *
     * @param food la nourriture à retirer
     */
    public void removeFood(Food food){
        foodStock.remove(food);
    }

    /**
     * Donne le contenu de la réserve.
     *
     * @return la liste des nourritures stockées
     */
    public List<Food> getFoodStock(){
        return foodStock;
    }

    /**
     * Ne fait rien : la réserve n'a pas d'activité.
     */
    @Override
    public void runActivities() {

    }
}
