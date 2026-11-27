package batiments;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests unitaires pour la classe Atelier")
class AtelierTest {

    @Test
    @DisplayName("Atelier s'instancie avec la superficie, capacité et propreté 'bon' par défaut")
    void testConstructeurAtelier() {
        Atelier atelier = new Atelier(300, 50);

        assertEquals(300, atelier.getSuperficie());
        assertEquals(50, atelier.getCapacite());
        assertEquals(Proprete.bon, atelier.getDegreProprete());
    }

    @Test
    @DisplayName("Atelier hérite de la classe Batiment")
    void testHeritageBatiment() {
        Atelier atelier = new Atelier(100, 10);
        assertInstanceOf(Batiment.class, atelier);
    }
}
