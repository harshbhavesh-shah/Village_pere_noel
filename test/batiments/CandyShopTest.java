package batiments;

import nourritures.Food;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import personnages.Elf;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static support.Console.capturer;
import static support.Peuplement.installer;

@DisplayName("Tests unitaires pour la classe Confiserie")
class CandyShopTest {

    private FoodStock storehouse;
    private CandyShop sweetShop;
    private Elf elf;

    @BeforeEach
    void setUp() {
        storehouse = new FoodStock(60, 10);
        sweetShop = new CandyShop(90, 12, storehouse);
        elf = new Elf("Bernard", "M", 350);
        installer(sweetShop, elf);
    }

    @Test
    @DisplayName("La réserve est fournie au constructeur ou par setReserve")
    void testReserve() {
        assertSame(storehouse, sweetShop.getStorehouse());

        CandyShop sansReserve = new CandyShop(90, 12);
        assertNull(sansReserve.getStorehouse());
        sansReserve.setStorehouse(storehouse);
        assertSame(storehouse, sansReserve.getStorehouse());
    }

    @Test
    @DisplayName("Un personnage affamé mange une nourriture de la réserve")
    void testRepas() {
        elf.increaseHunger(8);
        storehouse.increaseStock(Food.CHOCOLATSCHAUD, 2);

        sweetShop.runActivities();

        assertEquals(3, elf.getHunger());
        assertEquals(List.of(Food.CHOCOLATSCHAUD), storehouse.getFoodStock());
    }

    @Test
    @DisplayName("Un personnage sans faim ne consomme rien")
    void testSansFaim() {
        storehouse.addFood(Food.BISCUITS);

        sweetShop.runActivities();

        assertEquals(0, elf.getHunger());
        assertEquals(1, storehouse.getFoodStock().size());
    }

    @Test
    @DisplayName("Avec une réserve vide, la faim ne change pas et un message est affiché")
    void testReserveVide() {
        elf.increaseHunger(4);

        String sortie = capturer(sweetShop::runActivities);

        assertEquals(4, elf.getHunger());
        assertTrue(sortie.contains("la réserve est vide"));
    }

    @Test
    @DisplayName("Sans réserve, rien ne se passe")
    void testSansReserve() {
        sweetShop.setStorehouse(null);
        elf.increaseHunger(4);

        assertDoesNotThrow(sweetShop::runActivities);
        assertEquals(4, elf.getHunger());
    }
}
