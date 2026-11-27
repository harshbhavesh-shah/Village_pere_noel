package nourriture;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests unitaires pour la classe Guimauve")
class GuimauveTest {

    @Test
    @DisplayName("Guimauve s'instancie avec une valeur nutritive par défaut de 2")
    void testValeurNutritiveGuimauve() {
        Guimauve guimauve = new Guimauve();
        assertEquals(2, guimauve.getValeurNutritive(), "La guimauve doit avoir une valeur nutritive de 2");
    }

    @Test
    @DisplayName("Guimauve hérite de la classe Nourriture")
    void testHeritageNourriture() {
        Guimauve guimauve = new Guimauve();
        assertInstanceOf(Nourriture.class, guimauve, "Guimauve doit être une instance de Nourriture");
    }
}
