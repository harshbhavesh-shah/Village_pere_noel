package meutes;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static support.Console.capturer;

@DisplayName("Tests unitaires pour le lycanthrope d'une meute")
class LycanthropeMeuteTest {

    private Lycanthrope lycanthrope;

    @BeforeEach
    void setUp() {
        lycanthrope = new Lycanthrope("Fenrir", Sexe.MALE, CategorieAge.ADULTE, 8, 3);
    }

    @Test
    @DisplayName("Le constructeur crée un lycanthrope solitaire sous forme de loup")
    void testConstructeur() {
        assertEquals("Fenrir", lycanthrope.getName());
        assertEquals(Sexe.MALE, lycanthrope.getSex());
        assertEquals(CategorieAge.ADULTE, lycanthrope.getAgeCategory());
        assertEquals(8, lycanthrope.getForce());
        assertEquals(3, lycanthrope.getImpetuosityFactor());
        assertEquals(0, lycanthrope.getDominanceFactor());
        assertNull(lycanthrope.getRank());
        assertNull(lycanthrope.getPack());
        assertEquals(Forme.LOUP, lycanthrope.getForm());
        assertTrue(lycanthrope.isLoner());
    }

    @Test
    @DisplayName("La catégorie d'âge peut changer")
    void testCategorieAge() {
        lycanthrope.setAgeCategory(CategorieAge.VIEUX);
        assertEquals(CategorieAge.VIEUX, lycanthrope.getAgeCategory());
    }

    @Test
    @DisplayName("Rejoindre puis quitter une meute")
    void testMeute() {
        Meute pack = new Meute();
        lycanthrope.setPack(pack);
        assertSame(pack, lycanthrope.getPack());
        assertFalse(lycanthrope.isLoner());

        String sortie = capturer(lycanthrope::leavePack);

        assertTrue(sortie.contains("Fenrir se sépare de "));
        assertTrue(lycanthrope.isLoner());
    }

    @Test
    @DisplayName("seTransforme alterne entre la forme de loup et la forme humaine")
    void testTransformation() {
        lycanthrope.transform();
        assertEquals(Forme.HUMAIN, lycanthrope.getForm());
        lycanthrope.transform();
        assertEquals(Forme.LOUP, lycanthrope.getForm());
    }

    @Test
    @DisplayName("afficherCarac indique les caractéristiques d'un solitaire")
    void testAfficherSolitaire() {
        String sortie = capturer(lycanthrope::displayStats);

        assertTrue(sortie.contains("Nom : Fenrir"));
        assertTrue(sortie.contains("Force : 8"));
        assertTrue(sortie.contains("Solitaire : Fenrir"));
    }

    @Test
    @DisplayName("afficherCarac indique la meute d'un lycanthrope qui en a une")
    void testAfficherAvecMeute() {
        Meute pack = new Meute();
        lycanthrope.setPack(pack);

        String sortie = capturer(lycanthrope::displayStats);

        assertTrue(sortie.contains("Meute : " + pack));
        assertFalse(sortie.contains("Solitaire"));
    }

    @Disabled("A modifier")
    @Test
    @DisplayName("hurler et entendreHurler (à compléter) ne changent rien")
    void testHurlements() {
        //lycanthrope.howl();
        //lycanthrope.hearHowl();
        assertTrue(lycanthrope.isLoner());
        assertEquals(Forme.LOUP, lycanthrope.getForm());
    }

    @Test
    @DisplayName("Les rangs vont d'alpha à oméga avec leur lettre grecque")
    void testRangs() {
        assertEquals(24, Rang.values().length);
        assertEquals('α', Rang.ALPHA.getRank());
        assertEquals('ω', Rang.OMEGA.getRank());
    }

    @Test
    @DisplayName("Les types de hurlement sont définis")
    void testTypesHurlement() {
        assertEquals(4, TypeHurlement.values().length);
    }
}
