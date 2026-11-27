package nourriture;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests unitaires pour la classe Nourriture")
class NourritureTest {

    @Test
    @DisplayName("Le constructeur initialise correctement la valeur nutritive positive")
    void testConstructeurValeurPositive() {
        Nourriture nourriture = new Nourriture(15);
        assertEquals(15, nourriture.getValeurNutritive(), "La valeur nutritive doit correspondre à la valeur passée au constructeur");
    }

    @Test
    @DisplayName("Le constructeur accepte une valeur nutritive de zéro")
    void testConstructeurValeurZero() {
        Nourriture nourriture = new Nourriture(0);
        assertEquals(0, nourriture.getValeurNutritive(), "La valeur nutritive peut être 0");
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 5, 10, 100, 9999, Integer.MAX_VALUE})
    @DisplayName("getValeurNutritive retourne la valeur exacte pour diverses valeurs positives")
    void testValeursNutritivesDiverses(int valeur) {
        Nourriture nourriture = new Nourriture(valeur);
        assertEquals(valeur, nourriture.getValeurNutritive());
    }

    @Test
    @DisplayName("Le constructeur accepte une valeur nutritive négative")
    void testConstructeurValeurNegative() {
        Nourriture nourriture = new Nourriture(-5);
        assertEquals(-5, nourriture.getValeurNutritive());
    }
}
