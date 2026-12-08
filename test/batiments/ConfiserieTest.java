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

    private Reserve reserve;
    private Confiserie confiserie;
    private Elfe elfe;

    @BeforeEach
    void setUp() {
        reserve = new Reserve(60, 10);
        confiserie = new Confiserie(90, 12, reserve);
        elfe = new Elfe("Bernard", "M", 350);
        installer(confiserie, elfe);
    }

    @Test
    @DisplayName("La réserve est fournie au constructeur ou par setReserve")
    void testReserve() {
        assertSame(reserve, confiserie.getReserve());

        Confiserie sansReserve = new Confiserie(90, 12);
        assertNull(sansReserve.getReserve());
        sansReserve.setReserve(reserve);
        assertSame(reserve, sansReserve.getReserve());
    }

    @Test
    @DisplayName("Un personnage affamé mange une nourriture de la réserve")
    void testRepas() {
        elfe.augmenterFaim(8);
        reserve.augmenterReserve(Nourritures.CHOCOLATSCHAUD, 2);

        confiserie.executerActivites();

        assertEquals(3, elfe.getFaim());
        assertEquals(List.of(Nourritures.CHOCOLATSCHAUD), reserve.getStockDeNourriture());
    }

    @Test
    @DisplayName("Un personnage sans faim ne consomme rien")
    void testSansFaim() {
        reserve.addNourriture(Nourritures.BISCUITS);

        confiserie.executerActivites();

        assertEquals(0, elfe.getFaim());
        assertEquals(1, reserve.getStockDeNourriture().size());
    }

    @Test
    @DisplayName("Avec une réserve vide, la faim ne change pas et un message est affiché")
    void testReserveVide() {
        elfe.augmenterFaim(4);

        String sortie = capturer(confiserie::executerActivites);

        assertEquals(4, elfe.getFaim());
        assertTrue(sortie.contains("la réserve est vide"));
    }

    @Test
    @DisplayName("Sans réserve, rien ne se passe")
    void testSansReserve() {
        confiserie.setReserve(null);
        elfe.augmenterFaim(4);

        assertDoesNotThrow(confiserie::executerActivites);
        assertEquals(4, elfe.getFaim());
    }
}
