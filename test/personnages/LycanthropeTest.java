package personnages;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests unitaires pour la classe Lycanthrope")
class LycanthropeTest {

    @Test
    @DisplayName("Lycanthrope s'initialise avec la catégorie 'creature' et le type 'Lycanthrope'")
    void testInitialisationLycanthrope() throws Exception {
        Lycanthrope loup = new Lycanthrope("Remus", "M", 38);

        assertEquals(CategoriePersonnage.creature, loup.getCategorie());
        assertEquals(TypePersonnage.Lycanthrope, loup.getType());

        Field nomField = Personnage.class.getDeclaredField("nom");
        nomField.setAccessible(true);
        assertEquals("Remus", nomField.get(loup));

        Field sexeField = Personnage.class.getDeclaredField("sexe");
        sexeField.setAccessible(true);
        assertEquals("M", sexeField.get(loup));

        Field ageField = Personnage.class.getDeclaredField("age");
        ageField.setAccessible(true);
        assertEquals(38, ageField.get(loup));
    }

    @Test
    @DisplayName("Lycanthrope hérite de Personnage")
    void testHeritagePersonnage() {
        Lycanthrope loup = new Lycanthrope("Fenrir", "M", 40);
        assertInstanceOf(Personnage.class, loup);
    }
}
