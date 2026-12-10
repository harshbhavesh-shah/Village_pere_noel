package batiments;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import personnages.Elfe;
import personnages.Renne;

import static org.junit.jupiter.api.Assertions.*;
import static support.Peuplement.installer;

@DisplayName("Tests unitaires pour l'extérieur")
class ExterieurTest {

    @Test
    @DisplayName("L'extérieur accueille tout le monde, dans la limite de sa capacité")
    void testAccueil() {
        Exterieur exterieur = new Exterieur(3000, 1);

        assertTrue(exterieur.join(new Renne("Rodolphe", "M", 5)));
        assertFalse(exterieur.canAccept(new Elfe("Bernard", "M", 350)));
    }

    @Test
    @DisplayName("L'extérieur n'a pas d'activité")
    void testSansActivite() {
        Elfe elfe = new Elfe("Bernard", "M", 350);
        installer(new Exterieur(3000, 100), elfe).runActivities();

        assertEquals(10, elfe.getMagic());
        assertFalse(elfe.isResting());
    }

    @Test
    @DisplayName("getStats décrit l'extérieur et ses occupants, sans propreté")
    void testStats() {
        Elfe elfe = new Elfe("Bernard", "M", 350);
        Exterieur exterieur = installer(new Exterieur(3000, 100), elfe);

        String stats = exterieur.getStats();

        assertTrue(stats.contains("Capacité : 1/100"));
        assertTrue(stats.contains("Bernard, 350 ans, M"));
        assertFalse(stats.contains("Propreté"));
    }
}
