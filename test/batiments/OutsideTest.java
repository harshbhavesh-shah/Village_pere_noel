package batiments;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import personnages.Elfe;
import personnages.Renne;

import static org.junit.jupiter.api.Assertions.*;
import static support.Peuplement.installer;

@DisplayName("Tests unitaires pour l'extérieur")
class OutsideTest {

    @Test
    @DisplayName("L'extérieur accueille tout le monde, dans la limite de sa capacité")
    void testAccueil() {
        Outside outside = new Outside(3000, 1);

        assertTrue(outside.join(new Renne("Rodolphe", "M", 5)));
        assertFalse(outside.canAccept(new Elfe("Bernard", "M", 350)));
    }

    @Test
    @DisplayName("L'extérieur n'a pas d'activité")
    void testSansActivite() {
        Elfe elfe = new Elfe("Bernard", "M", 350);
        installer(new Outside(3000, 100), elfe).runActivities();

        assertEquals(10, elfe.getMagic());
        assertFalse(elfe.isResting());
    }

    @Test
    @DisplayName("getStats décrit l'extérieur et ses occupants, sans propreté")
    void testStats() {
        Elfe elfe = new Elfe("Bernard", "M", 350);
        Outside outside = installer(new Outside(3000, 100), elfe);

        String stats = outside.getStats();

        assertTrue(stats.contains("Capacité : 1/100"));
        assertTrue(stats.contains("Bernard, 350 ans, M"));
        assertFalse(stats.contains("Propreté"));
    }
}
