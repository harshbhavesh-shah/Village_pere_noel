package batiments;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests unitaires pour la classe Confiserie")
class ConfiserieTest {

    @Test
    @DisplayName("Confiserie s'instancie avec la superficie, capacité et propreté 'bon' par défaut")
    void testConstructeurConfiserie() {
        Confiserie confiserie = new Confiserie(150, 25);

        assertEquals(150, confiserie.getSuperficie());
        assertEquals(25, confiserie.getCapacite());
        assertEquals(Proprete.bon, confiserie.getDegreProprete());
    }

    @Test
    @DisplayName("Confiserie hérite de la classe Batiment")
    void testHeritageBatiment() {
        Confiserie confiserie = new Confiserie(90, 15);
        assertInstanceOf(Batiment.class, confiserie);
    }
}
