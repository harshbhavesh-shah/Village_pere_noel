package personnages;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests unitaires pour la classe Lutin")
class LutinTest {

    @Test
    @DisplayName("Lutin s'initialise avec la catégorie 'humanoide' et le type 'Lutin'")
    void testInitialisationLutin() throws Exception {
        Lutin lutin = new Lutin("Gildor", "M", 45);

        assertEquals(CategoriePersonnage.humanoide, lutin.getCategorie());
        assertEquals(TypePersonnage.Lutin, lutin.getType());

        Field nomField = Personnage.class.getDeclaredField("nom");
        nomField.setAccessible(true);
        assertEquals("Gildor", nomField.get(lutin));

        Field sexeField = Personnage.class.getDeclaredField("sexe");
        sexeField.setAccessible(true);
        assertEquals("M", sexeField.get(lutin));

        Field ageField = Personnage.class.getDeclaredField("age");
        ageField.setAccessible(true);
        assertEquals(45, ageField.get(lutin));
    }

    @Test
    @DisplayName("Lutin hérite de Personnage")
    void testHeritagePersonnage() {
        Lutin lutin = new Lutin("Puck", "M", 60);
        assertInstanceOf(Personnage.class, lutin);
    }
}
