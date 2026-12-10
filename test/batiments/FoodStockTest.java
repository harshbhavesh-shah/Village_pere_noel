package batiments;

import nourritures.Nourritures;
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
        storehouse.addFood(Nourritures.BISCUITS);
        storehouse.addFood(Nourritures.GRUAU);
        assertEquals(List.of(Nourritures.BISCUITS, Nourritures.GRUAU), storehouse.getFoodStock());
    }

    @Test
    @DisplayName("Une même nourriture peut être stockée plusieurs fois")
    void testAjouterDoublons() {
        storehouse.addFood(Nourritures.GUIMAUVES);
        storehouse.addFood(Nourritures.GUIMAUVES);
        assertEquals(2, storehouse.getFoodStock().size());
    }

    @Test
    @DisplayName("addNourriture ignore les ajouts au-delà de la capacité de stockage")
    void testCapaciteMaximale() {
        storehouse.addFood(Nourritures.BISCUITS);
        storehouse.addFood(Nourritures.GRUAU);
        storehouse.addFood(Nourritures.FRIANDISE);
        storehouse.addFood(Nourritures.CHOCOLATSCHAUD);
        assertEquals(3, storehouse.getFoodStock().size());
        assertFalse(storehouse.getFoodStock().contains(Nourritures.CHOCOLATSCHAUD));
    }

    @Test
    @DisplayName("Une réserve de capacité 0 n'accepte aucune nourriture")
    void testCapaciteNulle() {
        FoodStock vide = new FoodStock(10, 0);
        vide.addFood(Nourritures.BISCUITS);
        assertTrue(vide.getFoodStock().isEmpty());
    }

    @Test
    @DisplayName("removeNourriture retire une seule occurrence de la nourriture")
    void testRetirer() {
        storehouse.addFood(Nourritures.GRUAU);
        storehouse.addFood(Nourritures.GRUAU);
        storehouse.removeFood(Nourritures.GRUAU);
        assertEquals(List.of(Nourritures.GRUAU), storehouse.getFoodStock());
    }

    @Test
    @DisplayName("removeNourriture d'une nourriture absente ne change rien")
    void testRetirerAbsente() {
        storehouse.addFood(Nourritures.BISCUITS);
        storehouse.removeFood(Nourritures.FRIANDISE);
        assertEquals(List.of(Nourritures.BISCUITS), storehouse.getFoodStock());
    }

    @Test
    @DisplayName("Retirer une nourriture libère de la place dans la réserve")
    void testRetirerLibereDeLaPlace() {
        storehouse.addFood(Nourritures.BISCUITS);
        storehouse.addFood(Nourritures.GRUAU);
        storehouse.addFood(Nourritures.FRIANDISE);
        storehouse.removeFood(Nourritures.GRUAU);
        storehouse.addFood(Nourritures.CHOCOLATSCHAUD);
        assertTrue(storehouse.getFoodStock().contains(Nourritures.CHOCOLATSCHAUD));
    }

    @Test
    @DisplayName("augmenterReserve ajoute plusieurs unités d'une nourriture")
    void testAugmenterReserve() {
        storehouse.increaseStock(Nourritures.BISCUITS, 2);
        assertEquals(List.of(Nourritures.BISCUITS, Nourritures.BISCUITS), storehouse.getFoodStock());
    }

    @Test
    @DisplayName("augmenterReserve s'arrête à la capacité de stockage")
    void testAugmenterReserveCapacite() {
        storehouse.increaseStock(Nourritures.GRUAU, 10);
        assertEquals(3, storehouse.getFoodStock().size());
    }

    @Test
    @DisplayName("augmenterReserve avec une quantité nulle ou négative n'ajoute rien")
    void testAugmenterReserveQuantiteNulle() {
        storehouse.increaseStock(Nourritures.GRUAU, 0);
        storehouse.increaseStock(Nourritures.GRUAU, -2);
        assertTrue(storehouse.getFoodStock().isEmpty());
    }
}
