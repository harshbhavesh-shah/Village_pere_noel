package personnages;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests unitaires pour la classe Personnage")
class PersonnageTest {

    private Personnage personnage;

    @BeforeEach
    void setUp() {
        personnage = new Personnage("Nicolas", "M", 35, CategoriePersonnage.humanoide, TypePersonnage.Elfe);
    }

    private Object getFieldValue(String fieldName) throws Exception {
        Field field = Personnage.class.getDeclaredField(fieldName);
        field.setAccessible(true);
        return field.get(personnage);
    }

    @Test
    @DisplayName("Le constructeur initialise correctement tous les attributs")
    void testConstructeur() throws Exception {
        assertEquals("Nicolas", getFieldValue("nom"));
        assertEquals("M", getFieldValue("sexe"));
        assertEquals(35, getFieldValue("age"));
        assertEquals(0, getFieldValue("faim"), "faim doit être initialisée à 0");
        assertEquals(0, getFieldValue("fatigue"), "fatigue doit être initialisée à 0");
        assertEquals(0, getFieldValue("magie"), "magie doit être initialisée à 0");
        assertEquals(CategoriePersonnage.humanoide, personnage.getCategorie());
        assertEquals(TypePersonnage.Elfe, personnage.getType());
    }

    @Test
    @DisplayName("getCategorie retourne la catégorie correcte")
    void testGetCategorie() {
        assertEquals(CategoriePersonnage.humanoide, personnage.getCategorie());
    }

    @Test
    @DisplayName("getType retourne le type correct")
    void testGetType() {
        assertEquals(TypePersonnage.Elfe, personnage.getType());
    }

    @Test
    @DisplayName("augmenterMagie incrémente la magie de la valeur spécifiée")
    void testAugmenterMagie() throws Exception {
        personnage.augmenterMagie(10);
        assertEquals(10, getFieldValue("magie"));

        personnage.augmenterMagie(25);
        assertEquals(35, getFieldValue("magie"));
    }

    @Test
    @DisplayName("baisserMagie décrémente la magie de la valeur spécifiée")
    void testBaisserMagie() throws Exception {
        personnage.augmenterMagie(50);
        personnage.baisserMagie(20);
        assertEquals(30, getFieldValue("magie"));

        personnage.baisserMagie(40);
        assertEquals(-10, getFieldValue("magie"), "La magie peut descendre sous 0 selon l'implémentation actuelle");
    }

    @ParameterizedTest
    @CsvSource({
            "10, 5, 5",
            "0, 0, 0",
            "100, 20, 80",
            "15, 30, -15"
    })
    @DisplayName("Combinaison de hausse et baisse de magie")
    void testCombinaisonMagie(int hausse, int baisse, int resultatAttendu) throws Exception {
        personnage.augmenterMagie(hausse);
        personnage.baisserMagie(baisse);
        assertEquals(resultatAttendu, getFieldValue("magie"));
    }

    @Test
    @DisplayName("Les méthodes d'action s'exécutent sans lever d'exception")
    void testMethodesAction() {
        assertDoesNotThrow(() -> {
            personnage.emettreSon();
            personnage.seDeplacer();
            personnage.seRestaurer();
            personnage.seReposer();
            personnage.seMettreEnActivite();
        });
    }
}
