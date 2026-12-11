package meutes;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;
import static support.Console.capturer;

@DisplayName("Tests unitaires pour le lycanthrope d'une meute")
class WerewolfPackTest {

    private Werewolf werewolf;

    @BeforeEach
    void setUp() {
        werewolf = new Werewolf("Fenrir", Gender.MALE, AgeCategory.ADULTE, 8, 3);
    }

    @Test
    @DisplayName("Le constructeur crée un lycanthrope solitaire sous forme de loup")
    void testConstructeur() {
        assertEquals("Fenrir", werewolf.getName());
        assertEquals(Gender.MALE, werewolf.getSex());
        assertEquals(AgeCategory.ADULTE, werewolf.getAgeCategory());
        assertEquals(8, werewolf.getForce());
        assertEquals(3, werewolf.getImpetuosityFactor());
        assertEquals(0, werewolf.getDominanceFactor());
        assertNull(werewolf.getRank());
        assertNull(werewolf.getPack());
        assertEquals(Shape.WOLF, werewolf.getForm());
        assertTrue(werewolf.isLoner());
    }

    @Test
    @DisplayName("La catégorie d'âge peut changer")
    void testCategorieAge() {
        werewolf.setAgeCategory(AgeCategory.VIEUX);
        assertEquals(AgeCategory.VIEUX, werewolf.getAgeCategory());
    }

//    @Test
//    @DisplayName("Rejoindre puis quitter une meute")
//    void testMeute() {
//        Pack pack = new Pack();
//        werewolf.setPack(pack);
//        assertSame(pack, werewolf.getPack());
//        assertFalse(werewolf.isLoner());
//
//        String sortie = capturer(werewolf::leavePack);
//
//        assertTrue(sortie.contains("Fenrir se sépare de "));
//        assertTrue(werewolf.isLoner());
//    }

    @Test
    @DisplayName("seTransforme alterne entre la forme de loup et la forme humaine")
    void testTransformation() {
        Random random = new Random(42);
        werewolf.transform(random);
        assertEquals(Shape.HUMAN, werewolf.getForm());
        werewolf.transform(random);
        assertEquals(Shape.WOLF, werewolf.getForm());
    }

    @Test
    @DisplayName("afficherCarac indique les caractéristiques d'un solitaire")
    void testAfficherSolitaire() {
        String sortie = capturer(werewolf::displayStats);

        assertTrue(sortie.contains("Nom : Fenrir"));
        assertTrue(sortie.contains("Force : 8"));
        assertTrue(sortie.contains("Solitaire : Fenrir"));
    }

//    @Test
//    @DisplayName("afficherCarac indique la meute d'un lycanthrope qui en a une")
//    void testAfficherAvecMeute() {
//        Pack pack = new Pack();
//        werewolf.setPack(pack);
//
//        String sortie = capturer(werewolf::displayStats);
//
//        assertTrue(sortie.contains("Meute : " + pack));
//        assertFalse(sortie.contains("Solitaire"));
//    }

    @Test
    @DisplayName("Un hurlement est affiché")
    void testHurlements() {
        String sortie = capturer(() -> werewolf.howl(HowlType.APPEL, null, List.of(werewolf), false));
        assertTrue(werewolf.isLoner());
        assertEquals(Shape.WOLF, werewolf.getForm());
        assertTrue(sortie.contains("Fenrir : a fait un hurlement de type : APPEL"));
    }

    @Test
    @DisplayName("Les rangs vont d'alpha à oméga avec leur lettre grecque")
    void testRangs() {
        assertEquals(24, Rank.values().length);
        assertEquals('α', Rank.ALPHA.getRank());
        assertEquals('ω', Rank.OMEGA.getRank());
    }

    @Test
    @DisplayName("Les types de hurlement sont définis")
    void testTypesHurlement() {
        assertEquals(5, HowlType.values().length);
    }
}
