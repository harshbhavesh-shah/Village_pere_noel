package batiments;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests unitaires pour l'énumération Proprete")
class PropreteTest {

    @Test
    @DisplayName("Les niveaux de propreté vont de terrible à excellent")
    void testValeurs() {
        assertArrayEquals(new Proprete[]{Proprete.terrible, Proprete.mauvais, Proprete.correct,
                Proprete.bon, Proprete.excellent}, Proprete.values());
    }

    @ParameterizedTest(name = "{0} -> {1}")
    @CsvSource({
            "terrible, mauvais",
            "mauvais, correct",
            "correct, bon",
            "bon, excellent",
            "excellent, excellent"
    })
    @DisplayName("nettoyer monte d'un niveau sans dépasser excellent")
    void testNettoyer(Proprete avant, Proprete apres) {
        assertEquals(apres, avant.nettoyer());
    }

    @ParameterizedTest(name = "{0} -> {1}")
    @CsvSource({
            "excellent, bon",
            "bon, correct",
            "correct, mauvais",
            "mauvais, terrible",
            "terrible, terrible"
    })
    @DisplayName("salir descend d'un niveau sans dépasser terrible")
    void testSalir(Proprete avant, Proprete apres) {
        assertEquals(apres, avant.salir());
    }
}
