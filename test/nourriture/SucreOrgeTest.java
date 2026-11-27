package nourriture;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests unitaires pour la classe SucreOrge")
class SucreOrgeTest {

    @Test
    @DisplayName("SucreOrge s'instancie avec une valeur nutritive par défaut de 2")
    void testValeurNutritiveSucreOrge() {
        SucreOrge sucreOrge = new SucreOrge();
        assertEquals(2, sucreOrge.getValeurNutritive(), "Le sucre d'orge doit avoir une valeur nutritive de 2");
    }

    @Test
    @DisplayName("SucreOrge hérite de la classe Nourriture")
    void testHeritageNourriture() {
        SucreOrge sucreOrge = new SucreOrge();
        assertInstanceOf(Nourriture.class, sucreOrge, "SucreOrge doit être une instance de Nourriture");
    }
}
