package personnages;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests unitaires pour la classe Elfe")
class ElfeTest {

    @Test
    @DisplayName("Elfe s'initialise avec la catégorie 'humanoide' et le type 'Elfe'")
    void testInitialisationElfe() throws Exception {
        Elfe elfe = new Elfe("Legolas", "M", 200);

        assertEquals(CategoriePersonnage.humanoide, elfe.getCategorie());
        assertEquals(TypePersonnage.Elfe, elfe.getType());

        Field nomField = Personnage.class.getDeclaredField("nom");
        nomField.setAccessible(true);
        assertEquals("Legolas", nomField.get(elfe));

        Field sexeField = Personnage.class.getDeclaredField("sexe");
        sexeField.setAccessible(true);
        assertEquals("M", sexeField.get(elfe));

        Field ageField = Personnage.class.getDeclaredField("age");
        ageField.setAccessible(true);
        assertEquals(200, ageField.get(elfe));
    }

    @Test
    @DisplayName("Elfe hérite de Personnage")
    void testHeritagePersonnage() {
        Elfe elfe = new Elfe("Galadriel", "F", 500);
        assertInstanceOf(Personnage.class, elfe);
    }
}
