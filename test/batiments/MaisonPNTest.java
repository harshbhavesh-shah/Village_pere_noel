package batiments;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests unitaires pour la classe MaisonPN")
class MaisonPNTest {

    @Test
    @DisplayName("MaisonPN s'instancie avec superficie, capacité 0 et propreté 'bon'")
    void testConstructeurMaisonPN() {
        MaisonPN maison = new MaisonPN(250);

        assertEquals(250, maison.getSuperficie());
        assertEquals(0, maison.getCapacite(), "La capacité de la maison du Père Noël doit être 0");
        assertEquals(Proprete.bon, maison.getDegreProprete());
    }

    @Test
    @DisplayName("MaisonPN hérite de la classe Batiment")
    void testHeritageBatiment() {
        MaisonPN maison = new MaisonPN(300);
        assertInstanceOf(Batiment.class, maison);
    }
}
