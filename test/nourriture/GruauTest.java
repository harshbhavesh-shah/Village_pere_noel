package nourriture;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests unitaires pour la classe Gruau")
class GruauTest {

    @Test
    @DisplayName("Gruau s'instancie avec une valeur nutritive par défaut de 10")
    void testValeurNutritiveGruau() {
        Gruau gruau = new Gruau();
        assertEquals(10, gruau.getValeurNutritive(), "Le gruau doit avoir une valeur nutritive de 10");
    }

    @Test
    @DisplayName("Gruau hérite de la classe Nourriture")
    void testHeritageNourriture() {
        Gruau gruau = new Gruau();
        assertInstanceOf(Nourriture.class, gruau, "Gruau doit être une instance de Nourriture");
    }
}
