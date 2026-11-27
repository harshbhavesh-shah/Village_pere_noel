package personnages;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests unitaires pour l'énumération TypePersonnage")
class TypePersonnageTest {

    @Test
    @DisplayName("L'énumération contient exactement huit types de personnages")
    void testNombreDeValeurs() {
        TypePersonnage[] types = TypePersonnage.values();
        assertEquals(8, types.length, "Il doit y avoir exactement 8 types de personnages");
    }

    @ParameterizedTest
    @EnumSource(TypePersonnage.class)
    @DisplayName("Chaque type peut être converti en String et retrouvé par valueOf")
    void testValueOf(TypePersonnage type) {
        assertEquals(type, TypePersonnage.valueOf(type.name()));
    }

    @Test
    @DisplayName("Vérifie la présence exacte de tous les types attendus")
    void testValeursAttendues() {
        assertDoesNotThrow(() -> {
            TypePersonnage.valueOf("BonhommeDeNeige");
            TypePersonnage.valueOf("Elfe");
            TypePersonnage.valueOf("Enfant");
            TypePersonnage.valueOf("Esprit");
            TypePersonnage.valueOf("Fee");
            TypePersonnage.valueOf("Lutin");
            TypePersonnage.valueOf("Lycanthrope");
            TypePersonnage.valueOf("Renne");
        });
    }

    @Test
    @DisplayName("valueOf avec un type invalide lève une IllegalArgumentException")
    void testValueOfInvalide() {
        assertThrows(IllegalArgumentException.class, () -> TypePersonnage.valueOf("Inexistant"));
    }
}
