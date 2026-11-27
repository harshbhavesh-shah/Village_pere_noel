package nourriture;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests unitaires pour la classe Biscuit")
class BiscuitTest {

    @Test
    @DisplayName("Biscuit s'instancie avec une valeur nutritive par défaut de 4")
    void testValeurNutritiveBiscuit() {
        Biscuit biscuit = new Biscuit();
        assertEquals(4, biscuit.getValeurNutritive(), "Le biscuit doit avoir une valeur nutritive de 4");
    }

    @Test
    @DisplayName("Biscuit hérite de la classe Nourriture")
    void testHeritageNourriture() {
        Biscuit biscuit = new Biscuit();
        assertInstanceOf(Nourriture.class, biscuit, "Biscuit doit être une instance de Nourriture");
    }
}
