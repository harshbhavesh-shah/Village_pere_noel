package batiments;

import personnages.Personnage;
import nourritures.Nourritures;

import java.util.List;
import java.util.Random;

public class CandyShop extends Building {

    private FoodStock storehouse;
    private static final Random RANDOM = new Random();
    
    /**
     * Construit une confiserie sans réserve associée.
     *
     * @param area la superficie du bâtiment
     * @param capacity le nombre maximal de personnages accueillis
     */
    public CandyShop(int area, int capacity) {
    super(area, capacity, Cleanliness.bon);
}

    /**
     * Construit une confiserie approvisionnée par une réserve.
     *
     * @param area la superficie du bâtiment
     * @param capacity le nombre maximal de personnages accueillis
     * @param storehouse la réserve de nourriture utilisée
     */
    public CandyShop(int area, int capacity, FoodStock storehouse) {
        super(area, capacity, Cleanliness.bon);
        this.storehouse = storehouse;
    }

    /**
     * Donne la réserve qui approvisionne la confiserie.
     *
     * @return la réserve, ou {@code null} s'il n'y en a pas
     */
    public FoodStock getStorehouse() {
        return storehouse;
    }

    /**
     * Modifie la réserve qui approvisionne la confiserie.
     *
     * @param storehouse la nouvelle réserve
     */
    public void setStorehouse(FoodStock storehouse) {
        this.storehouse = storehouse;
    }

    /**
     * Choisit au hasard une nourriture dans la réserve.
     *
     * @return la nourriture choisie, ou {@code null} si la réserve est vide
     */
    private Nourritures pickFood() {
        List<Nourritures> stock = storehouse.getFoodStock();
        if (stock.isEmpty()) {
            return null;
        }
        return stock.get(RANDOM.nextInt(stock.size()));
    }

    /**
     * Nourrit les occupants qui ont faim avec la nourriture de la réserve.
     */
    @Override
    public void runActivities() {
        for (Personnage character : getCharacters()) {
            if (storehouse == null) {
                continue;
            }
            if (character.getHunger() <= 0) {
                continue;
            }
            Nourritures food = pickFood();
            if (food == null) {
                System.out.println(character.getName() + " : la réserve est vide, rien à manger !");
            } else {
                storehouse.removeFood(food);
                character.eat(food);
            }
        }
    }
    
}
