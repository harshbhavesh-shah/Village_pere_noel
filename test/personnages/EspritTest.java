package personnages;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests unitaires pour la classe Esprit")
class EspritTest {

    @Test
    @DisplayName("Esprit s'initialise avec la catégorie 'creature' et le type 'Esprit'")
    void testInitialisationEsprit() throws Exception {
        Esprit esprit = new Esprit("Casper", "Autre", 120);

        assertEquals(CategoriePersonnage.creature, esprit.getCategorie());
        assertEquals(TypePersonnage.Esprit, esprit.getType());

        Field nomField = Personnage.class.getDeclaredField("nom");
        nomField.setAccessible(true);
        assertEquals("Casper", nomField.get(esprit));

        Field sexeField = Personnage.class.getDeclaredField("sexe");
        sexeField.setAccessible(true);
        assertEquals("Autre", sexeField.get(esprit));

        Field ageField = Personnage.class.getDeclaredField("age");
        ageField.setAccessible(true);
        assertEquals(120, ageField.get(esprit));
    }

    @Test
    @DisplayName("Esprit hérite de Personnage")
    void testHeritagePersonnage() {
        Esprit esprit = new Esprit("Spectre", "Inconnu", 1000);
        assertInstanceOf(Personnage.class, esprit);
    }
}
