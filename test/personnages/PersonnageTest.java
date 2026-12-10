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

    private Personnage personnage;

    @BeforeEach
    void setUp() {
        personnage = new Renne("Tornade", "F", 7);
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
        assertEquals("Tornade", personnage.getNom());
        assertEquals("F", personnage.getSexe());
        assertEquals(7, personnage.getAge());
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("tousLesPersonnages")
    @DisplayName("Chaque personnage commence avec faim 0, fatigue 0, magie 10 et sans bâtiment")
    void testValeursInitiales(String type, Personnage p) {
        assertEquals(0, p.getFaim());
        assertEquals(0, p.getFatigue());
        assertEquals(10, p.getMagie());
        assertNull(p.getBatiment());
        assertFalse(p.estEnRepos());
        assertFalse(p.estBruyant());
    }

    @Test
    @DisplayName("La magie augmente, baisse et peut devenir négative")
    void testMagie() {
        personnage.augmenterMagie(5);
        assertEquals(15, personnage.getMagie());
        personnage.baisserMagie(20);
        assertEquals(-5, personnage.getMagie());
    }

    @Test
    @DisplayName("La faim et la fatigue augmentent et diminuent")
    void testFaimEtFatigue() {
        personnage.augmenterFaim(5);
        personnage.augmenterFatigue(4);
        personnage.diminuerFaim(2);
        personnage.diminuerFatigue(1);
        assertEquals(3, personnage.getFaim());
        assertEquals(3, personnage.getFatigue());
    }

    @Test
    @DisplayName("emettreSon rend bruyant et resetBruyant annule cet état")
    void testBruit() {
        personnage.emettreSon();
        assertTrue(personnage.estBruyant());
        personnage.resetBruyant();
        assertFalse(personnage.estBruyant());
    }

    @Test
    @DisplayName("seReposer met au repos et retire 2 de fatigue")
    void testSeReposer() {
        personnage.augmenterFatigue(5);
        personnage.seReposer();
        assertTrue(personnage.estEnRepos());
        assertEquals(3, personnage.getFatigue());
    }

    @Test
    @DisplayName("Se reposer sans fatigue ne rend pas la fatigue négative")
    void testSeReposerSansFatigue() {
        personnage.seReposer();
        assertEquals(0, personnage.getFatigue());
    }

    @Test
    @DisplayName("La fatigue ne descend pas sous 0")
    void testFatigueMinimale() {
        personnage.augmenterFatigue(1);
        personnage.seReposer();
        assertEquals(0, personnage.getFatigue());
    }

    @Test
    @DisplayName("seMettreEnActivite et seDeplacer mettent fin au repos")
    void testFinDuRepos() {
        personnage.seReposer();
        personnage.seMettreEnActivite();
        assertFalse(personnage.estEnRepos());

        personnage.seReposer();
        personnage.seDeplacer();
        assertFalse(personnage.estEnRepos());
    }

    @Test
    @DisplayName("seRestaurer diminue la faim selon la valeur nutritive")
    void testSeRestaurer() {
        personnage.augmenterFaim(8);
        personnage.seRestaurer(Nourritures.BISCUITS);
        assertEquals(5, personnage.getFaim());
    }

    @Test
    @DisplayName("Manger sans avoir faim ne change pas la faim")
    void testSeRestaurerSansFaim() {
        personnage.seRestaurer(Nourritures.BISCUITS);
        assertEquals(0, personnage.getFaim());
    }

    @Test
    @DisplayName("La faim ne descend pas sous 0")
    void testFaimMinimale() {
        personnage.augmenterFaim(1);
        personnage.seRestaurer(Nourritures.CHOCOLATSCHAUD);
        assertEquals(0, personnage.getFaim());
    }

    @Test
    @DisplayName("Chaque personnage reçoit un identifiant différent")
    void testIdentifiantsUniques() {
        Personnage autre = new Elfe("Bernard", "M", 350);
        assertNotEquals(personnage.getId(), autre.getId());
        assertTrue(personnage.toString().contains("(" + personnage.getId() + ")"));
    }
}
