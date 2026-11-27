package nourriture;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests unitaires pour la classe Bonbon")
class BonbonTest {

    @Test
    @DisplayName("Bonbon s'instancie avec une valeur nutritive par défaut de 1")
    void testValeurNutritiveBonbon() {
        Bonbon bonbon = new Bonbon();
        assertEquals(1, bonbon.getValeurNutritive(), "Le bonbon doit avoir une valeur nutritive de 1");
    }

    @Test
    @DisplayName("Bonbon hérite de la classe Nourriture")
    void testHeritageNourriture() {
        Bonbon bonbon = new Bonbon();
        assertInstanceOf(Nourriture.class, bonbon, "Bonbon doit être une instance de Nourriture");
    }
}
