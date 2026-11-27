package personnages;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests unitaires pour l'énumération CategoriePersonnage")
class CategoriePersonnageTest {

    @Test
    @DisplayName("L'énumération contient exactement deux valeurs")
    void testNombreDeValeurs() {
        CategoriePersonnage[] categories = CategoriePersonnage.values();
        assertEquals(2, categories.length, "Il doit y avoir exactement 2 catégories");
    }

    @ParameterizedTest
    @EnumSource(CategoriePersonnage.class)
    @DisplayName("Chaque catégorie peut être convertie en String et retrouvée par valueOf")
    void testValueOf(CategoriePersonnage categorie) {
        assertEquals(categorie, CategoriePersonnage.valueOf(categorie.name()));
    }

    @Test
    @DisplayName("Vérifie la présence exacte des catégories 'humanoide' et 'creature'")
    void testValeursSpecifiques() {
        assertNotNull(CategoriePersonnage.valueOf("humanoide"));
        assertNotNull(CategoriePersonnage.valueOf("creature"));
    }

    @Test
    @DisplayName("valueOf avec un nom invalide lève une IllegalArgumentException")
    void testValueOfInvalide() {
        assertThrows(IllegalArgumentException.class, () -> CategoriePersonnage.valueOf("invalide"));
    }
}
