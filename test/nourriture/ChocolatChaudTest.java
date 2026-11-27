package nourriture;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests unitaires pour la classe ChocolatChaud")
class ChocolatChaudTest {

    @Test
    @DisplayName("ChocolatChaud s'instancie avec une valeur nutritive par défaut de 5")
    void testValeurNutritiveChocolatChaud() {
        ChocolatChaud chocolat = new ChocolatChaud();
        assertEquals(5, chocolat.getValeurNutritive(), "Le chocolat chaud doit avoir une valeur nutritive de 5");
    }

    @Test
    @DisplayName("ChocolatChaud hérite de la classe Nourriture")
    void testHeritageNourriture() {
        ChocolatChaud chocolat = new ChocolatChaud();
        assertInstanceOf(Nourriture.class, chocolat, "ChocolatChaud doit être une instance de Nourriture");
    }
}
