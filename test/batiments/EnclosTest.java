package batiments;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import personnages.TypePersonnage;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests unitaires pour la classe Enclos")
class EnclosTest {

    @Test
    @DisplayName("Enclos s'instancie avec superficie, capacité, type de personnage et propreté 'bon'")
    void testConstructeurEnclos() throws Exception {
        Enclos enclos = new Enclos(500, 12, TypePersonnage.Renne);

        assertEquals(500, enclos.getSuperficie());
        assertEquals(12, enclos.getCapacite());
        assertEquals(Proprete.bon, enclos.getDegreProprete());

        Field typeField = Enclos.class.getDeclaredField("type");
        typeField.setAccessible(true);
        assertEquals(TypePersonnage.Renne, typeField.get(enclos));
    }

    @Test
    @DisplayName("Enclos hérite de la classe Batiment")
    void testHeritageBatiment() {
        Enclos enclos = new Enclos(200, 4, TypePersonnage.Lycanthrope);
        assertInstanceOf(Batiment.class, enclos);
    }
}
