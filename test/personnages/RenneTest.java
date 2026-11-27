package personnages;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests unitaires pour la classe Renne")
class RenneTest {

    @Test
    @DisplayName("Renne s'initialise avec la catégorie 'creature' et le type 'Renne'")
    void testInitialisationRenne() throws Exception {
        Renne renne = new Renne("Rodolphe", "M", 5);

        assertEquals(CategoriePersonnage.creature, renne.getCategorie());
        assertEquals(TypePersonnage.Renne, renne.getType());

        Field nomField = Personnage.class.getDeclaredField("nom");
        nomField.setAccessible(true);
        assertEquals("Rodolphe", nomField.get(renne));

        Field sexeField = Personnage.class.getDeclaredField("sexe");
        sexeField.setAccessible(true);
        assertEquals("M", sexeField.get(renne));

        Field ageField = Personnage.class.getDeclaredField("age");
        ageField.setAccessible(true);
        assertEquals(5, ageField.get(renne));
    }

    @Test
    @DisplayName("Renne hérite de Personnage")
    void testHeritagePersonnage() {
        Renne renne = new Renne("Tornade", "F", 4);
        assertInstanceOf(Personnage.class, renne);
    }
}
