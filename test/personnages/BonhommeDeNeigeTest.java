package personnages;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests unitaires pour la classe BonhommeDeNeige")
class BonhommeDeNeigeTest {

    @Test
    @DisplayName("BonhommeDeNeige s'initialise avec la catégorie 'creature' et le type 'BonhommeDeNeige'")
    void testInitialisationBonhommeDeNeige() throws Exception {
        BonhommeDeNeige bonhomme = new BonhommeDeNeige("Olaf", "M", 3);

        assertEquals(CategoriePersonnage.creature, bonhomme.getCategorie());
        assertEquals(TypePersonnage.BonhommeDeNeige, bonhomme.getType());

        Field nomField = Personnage.class.getDeclaredField("nom");
        nomField.setAccessible(true);
        assertEquals("Olaf", nomField.get(bonhomme));

        Field sexeField = Personnage.class.getDeclaredField("sexe");
        sexeField.setAccessible(true);
        assertEquals("M", sexeField.get(bonhomme));

        Field ageField = Personnage.class.getDeclaredField("age");
        ageField.setAccessible(true);
        assertEquals(3, ageField.get(bonhomme));
    }

    @Test
    @DisplayName("BonhommeDeNeige hérite de Personnage")
    void testHeritagePersonnage() {
        BonhommeDeNeige bonhomme = new BonhommeDeNeige("Frosty", "M", 5);
        assertInstanceOf(Personnage.class, bonhomme);
    }
}
