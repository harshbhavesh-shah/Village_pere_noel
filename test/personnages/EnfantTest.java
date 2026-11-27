package personnages;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests unitaires pour la classe Enfant")
class EnfantTest {

    @Test
    @DisplayName("Enfant s'initialise avec la catégorie 'humanoide' et le type 'Enfant'")
    void testInitialisationEnfant() throws Exception {
        Enfant enfant = new Enfant("Lucas", "M", 8);

        assertEquals(CategoriePersonnage.humanoide, enfant.getCategorie());
        assertEquals(TypePersonnage.Enfant, enfant.getType());

        Field nomField = Personnage.class.getDeclaredField("nom");
        nomField.setAccessible(true);
        assertEquals("Lucas", nomField.get(enfant));

        Field sexeField = Personnage.class.getDeclaredField("sexe");
        sexeField.setAccessible(true);
        assertEquals("M", sexeField.get(enfant));

        Field ageField = Personnage.class.getDeclaredField("age");
        ageField.setAccessible(true);
        assertEquals(8, ageField.get(enfant));
    }

    @Test
    @DisplayName("Enfant hérite de Personnage")
    void testHeritagePersonnage() {
        Enfant enfant = new Enfant("Emma", "F", 7);
        assertInstanceOf(Personnage.class, enfant);
    }
}
