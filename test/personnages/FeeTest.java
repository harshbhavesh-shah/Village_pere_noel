package personnages;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests unitaires pour la classe Fee")
class FeeTest {

    @Test
    @DisplayName("Fee s'initialise avec la catégorie 'humanoide' et le type 'Fee'")
    void testInitialisationFee() throws Exception {
        Fee fee = new Fee("Clochette", "F", 100);

        assertEquals(CategoriePersonnage.humanoide, fee.getCategorie());
        assertEquals(TypePersonnage.Fee, fee.getType());

        Field nomField = Personnage.class.getDeclaredField("nom");
        nomField.setAccessible(true);
        assertEquals("Clochette", nomField.get(fee));

        Field sexeField = Personnage.class.getDeclaredField("sexe");
        sexeField.setAccessible(true);
        assertEquals("F", sexeField.get(fee));

        Field ageField = Personnage.class.getDeclaredField("age");
        ageField.setAccessible(true);
        assertEquals(100, ageField.get(fee));
    }

    @Test
    @DisplayName("Fee hérite de Personnage")
    void testHeritagePersonnage() {
        Fee fee = new Fee("Viviane", "F", 300);
        assertInstanceOf(Personnage.class, fee);
    }
}
