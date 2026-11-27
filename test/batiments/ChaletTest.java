package batiments;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests unitaires pour la classe Chalet")
class ChaletTest {

    @Test
    @DisplayName("Chalet s'instancie avec la superficie, capacité et propreté 'bon' par défaut")
    void testConstructeurChalet() {
        Chalet chalet = new Chalet(80, 6);

        assertEquals(80, chalet.getSuperficie());
        assertEquals(6, chalet.getCapacite());
        assertEquals(Proprete.bon, chalet.getDegreProprete());
    }

    @Test
    @DisplayName("Chalet hérite de la classe Batiment")
    void testHeritageBatiment() {
        Chalet chalet = new Chalet(120, 8);
        assertInstanceOf(Batiment.class, chalet);
    }
}
