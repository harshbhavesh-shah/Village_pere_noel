package batiments;

import nourritures.Nourritures;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import personnages.Elfe;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static support.Console.capturer;
import static support.Peuplement.installer;

@DisplayName("Tests unitaires pour la classe Confiserie")
class ConfiserieTest {

    private Reserve storehouse;
    private Confiserie sweetShop;
    private Elfe elfe;

    @BeforeEach
    void setUp() {
        storehouse = new Reserve(60, 10);
        sweetShop = new Confiserie(90, 12, storehouse);
        elfe = new Elfe("Bernard", "M", 350);
        installer(sweetShop, elfe);
    }

    @Test
    @DisplayName("La réserve est fournie au constructeur ou par setReserve")
    void testReserve() {
        assertSame(storehouse, sweetShop.getStorehouse());

        Confiserie sansReserve = new Confiserie(90, 12);
        assertNull(sansReserve.getStorehouse());
        sansReserve.setStorehouse(storehouse);
        assertSame(storehouse, sansReserve.getStorehouse());
    }

    @Test
    @DisplayName("Un personnage affamé mange une nourriture de la réserve")
    void testRepas() {
        elfe.increaseHunger(8);
        storehouse.increaseStock(Nourritures.CHOCOLATSCHAUD, 2);

        sweetShop.runActivities();

        assertEquals(3, elfe.getHunger());
        assertEquals(List.of(Nourritures.CHOCOLATSCHAUD), storehouse.getFoodStock());
    }

    @Test
    @DisplayName("Un personnage sans faim ne consomme rien")
    void testSansFaim() {
        storehouse.addFood(Nourritures.BISCUITS);

        sweetShop.runActivities();

        assertEquals(0, elfe.getHunger());
        assertEquals(1, storehouse.getFoodStock().size());
    }

    @Test
    @DisplayName("Avec une réserve vide, la faim ne change pas et un message est affiché")
    void testReserveVide() {
        elfe.increaseHunger(4);

        String sortie = capturer(sweetShop::runActivities);

        assertEquals(4, elfe.getHunger());
        assertTrue(sortie.contains("la réserve est vide"));
    }

    @Test
    @DisplayName("Sans réserve, rien ne se passe")
    void testSansReserve() {
        sweetShop.setStorehouse(null);
        elfe.increaseHunger(4);

        assertDoesNotThrow(sweetShop::runActivities);
        assertEquals(4, elfe.getHunger());
    }
}
