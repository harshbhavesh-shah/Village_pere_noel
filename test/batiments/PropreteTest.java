package batiments;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests unitaires pour l'énumération Proprete")
class PropreteTest {

    @Test
    @DisplayName("L'énumération contient exactement trois niveaux de propreté")
    void testNombreDeValeurs() {
        Proprete[] valeurs = Proprete.values();
        assertEquals(3, valeurs.length, "Il doit y avoir exactement 3 niveaux de propreté");
    }

    @ParameterizedTest
    @EnumSource(Proprete.class)
    @DisplayName("Chaque niveau peut être converti en String et retrouvé par valueOf")
    void testValueOf(Proprete proprete) {
        assertEquals(proprete, Proprete.valueOf(proprete.name()));
    }

    @Test
    @DisplayName("Vérifie la présence exacte des niveaux 'mauvais', 'correct' et 'bon'")
    void testNiveauxSpecifiques() {
        assertNotNull(Proprete.valueOf("mauvais"));
        assertNotNull(Proprete.valueOf("correct"));
        assertNotNull(Proprete.valueOf("bon"));
    }

    @Test
    @DisplayName("valueOf avec un niveau invalide lève une IllegalArgumentException")
    void testValueOfInvalide() {
        assertThrows(IllegalArgumentException.class, () -> Proprete.valueOf("impeccable"));
    }
}
