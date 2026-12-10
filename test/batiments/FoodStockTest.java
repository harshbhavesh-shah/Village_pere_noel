package batiments;

import nourritures.Food;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests unitaires pour la classe Reserve")
class FoodStockTest {

    private FoodStock storehouse;

    @BeforeEach
    void setUp() {
        storehouse = new FoodStock(60, 3);
    }

    @Test
    @DisplayName("Une nouvelle réserve est vide")
    void testReserveVide() {
        assertTrue(storehouse.getFoodStock().isEmpty());
    }

    @Test
    @DisplayName("addNourriture ajoute la nourriture au stock")
    void testAjouter() {
        storehouse.addFood(Food.BISCUITS);
        storehouse.addFood(Food.GRUAU);
        assertEquals(List.of(Food.BISCUITS, Food.GRUAU), storehouse.getFoodStock());
    }

    @Test
    @DisplayName("Une même nourriture peut être stockée plusieurs fois")
    void testAjouterDoublons() {
        storehouse.addFood(Food.GUIMAUVES);
        storehouse.addFood(Food.GUIMAUVES);
        assertEquals(2, storehouse.getFoodStock().size());
    }

    @Test
    @DisplayName("addNourriture ignore les ajouts au-delà de la capacité de stockage")
    void testCapaciteMaximale() {
        storehouse.addFood(Food.BISCUITS);
        storehouse.addFood(Food.GRUAU);
        storehouse.addFood(Food.FRIANDISE);
        storehouse.addFood(Food.CHOCOLATSCHAUD);
        assertEquals(3, storehouse.getFoodStock().size());
        assertFalse(storehouse.getFoodStock().contains(Food.CHOCOLATSCHAUD));
    }

    @Test
    @DisplayName("Une réserve de capacité 0 n'accepte aucune nourriture")
    void testCapaciteNulle() {
        FoodStock vide = new FoodStock(10, 0);
        vide.addFood(Food.BISCUITS);
        assertTrue(vide.getFoodStock().isEmpty());
    }

    @Test
    @DisplayName("removeNourriture retire une seule occurrence de la nourriture")
    void testRetirer() {
        storehouse.addFood(Food.GRUAU);
        storehouse.addFood(Food.GRUAU);
        storehouse.removeFood(Food.GRUAU);
        assertEquals(List.of(Food.GRUAU), storehouse.getFoodStock());
    }

    @Test
    @DisplayName("removeNourriture d'une nourriture absente ne change rien")
    void testRetirerAbsente() {
        storehouse.addFood(Food.BISCUITS);
        storehouse.removeFood(Food.FRIANDISE);
        assertEquals(List.of(Food.BISCUITS), storehouse.getFoodStock());
    }

    @Test
    @DisplayName("Retirer une nourriture libère de la place dans la réserve")
    void testRetirerLibereDeLaPlace() {
        storehouse.addFood(Food.BISCUITS);
        storehouse.addFood(Food.GRUAU);
        storehouse.addFood(Food.FRIANDISE);
        storehouse.removeFood(Food.GRUAU);
        storehouse.addFood(Food.CHOCOLATSCHAUD);
        assertTrue(storehouse.getFoodStock().contains(Food.CHOCOLATSCHAUD));
    }

    @Test
    @DisplayName("augmenterReserve ajoute plusieurs unités d'une nourriture")
    void testAugmenterReserve() {
        storehouse.increaseStock(Food.BISCUITS, 2);
        assertEquals(List.of(Food.BISCUITS, Food.BISCUITS), storehouse.getFoodStock());
    }

    @Test
    @DisplayName("augmenterReserve s'arrête à la capacité de stockage")
    void testAugmenterReserveCapacite() {
        storehouse.increaseStock(Food.GRUAU, 10);
        assertEquals(3, storehouse.getFoodStock().size());
    }

    @Test
    @DisplayName("augmenterReserve avec une quantité nulle ou négative n'ajoute rien")
    void testAugmenterReserveQuantiteNulle() {
        storehouse.increaseStock(Food.GRUAU, 0);
        storehouse.increaseStock(Food.GRUAU, -2);
        assertTrue(storehouse.getFoodStock().isEmpty());
    }
}
