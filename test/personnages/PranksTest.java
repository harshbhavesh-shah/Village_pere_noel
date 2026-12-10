package personnages;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests unitaires pour l'énumération Farces")
class PranksTest {

    @Test
    @DisplayName("L'énumération contient exactement les quatre farces prévues")
    void testValeurs() {
        assertArrayEquals(
                new Pranks[]{Pranks.laitMagique, Pranks.soupeBas, Pranks.papierRouler, Pranks.yeuxRemuant},
                Pranks.values());
    }

    @Test
    @DisplayName("valueOf retrouve une farce par son nom")
    void testValueOf() {
        assertEquals(Pranks.soupeBas, Pranks.valueOf("soupeBas"));
    }

    @Test
    @DisplayName("valueOf avec un nom inconnu lève une IllegalArgumentException")
    void testValueOfInconnu() {
        assertThrows(IllegalArgumentException.class, () -> Pranks.valueOf("inconnue"));
    }

    @Test
    @DisplayName("Chaque farce a une description")
    void testDescriptions() {
        for (Pranks prank : Pranks.values()) {
            assertFalse(prank.getDescription().isBlank());
        }
    }
}
