package batiments;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests unitaires pour la classe TourHorloge")
class TourHorlogeTest {

    @Test
    @DisplayName("TourHorloge s'instancie avec superficie, capacité 0 et propreté 'bon'")
    void testConstructeurTourHorloge() {
        TourHorloge tour = new TourHorloge(100);

        assertEquals(100, tour.getSuperficie());
        assertEquals(0, tour.getCapacite(), "La capacité de la tour de l'horloge doit être 0");
        assertEquals(Proprete.bon, tour.getDegreProprete());
    }

    @Test
    @DisplayName("TourHorloge hérite de la classe Batiment")
    void testHeritageBatiment() {
        TourHorloge tour = new TourHorloge(150);
        assertInstanceOf(Batiment.class, tour);
    }
}
