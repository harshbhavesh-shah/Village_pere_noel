package personnages;

import nourritures.Nourritures;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests unitaires pour la classe Personnage")
class PersonnageTest {

    private Personnage character;

    @BeforeEach
    void setUp() {
        character = new Renne("Tornade", "F", 7);
    }

    static Stream<Arguments> tousLesPersonnages() {
        return Stream.of(
                Arguments.of("Elfe", new Elfe("Bernard", "M", 350)),
                Arguments.of("Lutin", new Lutin("Fizzy", "M", 80)),
                Arguments.of("Fee", new Fee("Clochette", "F", 120)),
                Arguments.of("Enfant", new Enfant("Léa", "F", 8)),
                Arguments.of("Renne", new Renne("Rodolphe", "M", 5)),
                Arguments.of("Esprit", new Esprit("Noël", "M", 500)),
                Arguments.of("Lycanthrope", new Lycanthrope("Garou", "M", 40)),
                Arguments.of("BonshommeDeNeige", new BonshommeDeNeige("Olaf", "M", 3))
        );
    }

    @Test
    @DisplayName("Le constructeur enregistre le nom, le sexe et l'âge")
    void testConstructeur() {
        assertEquals("Tornade", character.getName());
        assertEquals("F", character.getSex());
        assertEquals(7, character.getAge());
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("tousLesPersonnages")
    @DisplayName("Chaque personnage commence avec faim 0, fatigue 0, magie 10 et sans bâtiment")
    void testValeursInitiales(String type, Personnage p) {
        assertEquals(0, p.getHunger());
        assertEquals(0, p.getFatigue());
        assertEquals(10, p.getMagic());
        assertNull(p.getBuilding());
        assertFalse(p.isResting());
        assertFalse(p.isNoisy());
    }

    @Test
    @DisplayName("La magie augmente, baisse et peut devenir négative")
    void testMagie() {
        character.increaseMagic(5);
        assertEquals(15, character.getMagic());
        character.decreaseMagic(20);
        assertEquals(-5, character.getMagic());
    }

    @Test
    @DisplayName("La faim et la fatigue augmentent et diminuent")
    void testFaimEtFatigue() {
        character.increaseHunger(5);
        character.increaseFatigue(4);
        character.decreaseHunger(2);
        character.decreaseFatigue(1);
        assertEquals(3, character.getHunger());
        assertEquals(3, character.getFatigue());
    }

    @Test
    @DisplayName("emettreSon rend bruyant et resetBruyant annule cet état")
    void testBruit() {
        character.makeNoise();
        assertTrue(character.isNoisy());
        character.resetNoisy();
        assertFalse(character.isNoisy());
    }

    @Test
    @DisplayName("seReposer met au repos et retire 2 de fatigue")
    void testSeReposer() {
        character.increaseFatigue(5);
        character.rest();
        assertTrue(character.isResting());
        assertEquals(3, character.getFatigue());
    }

    @Test
    @DisplayName("Se reposer sans fatigue ne rend pas la fatigue négative")
    void testSeReposerSansFatigue() {
        character.rest();
        assertEquals(0, character.getFatigue());
    }

    @Test
    @DisplayName("La fatigue ne descend pas sous 0")
    void testFatigueMinimale() {
        character.increaseFatigue(1);
        character.rest();
        assertEquals(0, character.getFatigue());
    }

    @Test
    @DisplayName("seMettreEnActivite et seDeplacer mettent fin au repos")
    void testFinDuRepos() {
        character.rest();
        character.becomeActive();
        assertFalse(character.isResting());

        character.rest();
        character.move();
        assertFalse(character.isResting());
    }

    @Test
    @DisplayName("seRestaurer diminue la faim selon la valeur nutritive")
    void testSeRestaurer() {
        character.increaseHunger(8);
        character.eat(Nourritures.BISCUITS);
        assertEquals(5, character.getHunger());
    }

    @Test
    @DisplayName("Manger sans avoir faim ne change pas la faim")
    void testSeRestaurerSansFaim() {
        character.eat(Nourritures.BISCUITS);
        assertEquals(0, character.getHunger());
    }

    @Test
    @DisplayName("La faim ne descend pas sous 0")
    void testFaimMinimale() {
        character.increaseHunger(1);
        character.eat(Nourritures.CHOCOLATSCHAUD);
        assertEquals(0, character.getHunger());
    }

    @Test
    @DisplayName("Chaque personnage reçoit un identifiant différent")
    void testIdentifiantsUniques() {
        Personnage autre = new Elfe("Bernard", "M", 350);
        assertNotEquals(character.getId(), autre.getId());
        assertTrue(character.toString().contains("(" + character.getId() + ")"));
    }
}
