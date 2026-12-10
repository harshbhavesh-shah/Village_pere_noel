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
        assertEquals("Fenrir", lycanthrope.getNom());
        assertEquals(Sexe.MALE, lycanthrope.getSexe());
        assertEquals(CategorieAge.ADULTE, lycanthrope.getCategorieAge());
        assertEquals(8, lycanthrope.getForce());
        assertEquals(3, lycanthrope.getFacteurImpetuosite());
        assertEquals(0, lycanthrope.getFacteurDomination());
        assertNull(lycanthrope.getRang());
        assertNull(lycanthrope.getMeute());
        assertEquals(Forme.LOUP, lycanthrope.getForme());
        assertTrue(lycanthrope.estSolitaire());
    }

    @Test
    @DisplayName("La catégorie d'âge peut changer")
    void testCategorieAge() {
        lycanthrope.setCategorieAge(CategorieAge.VIEUX);
        assertEquals(CategorieAge.VIEUX, lycanthrope.getCategorieAge());
    }

    @Test
    @DisplayName("Rejoindre puis quitter une meute")
    void testMeute() {
        Meute meute = new Meute();
        lycanthrope.setMeute(meute);
        assertSame(meute, lycanthrope.getMeute());
        assertFalse(lycanthrope.estSolitaire());

        String sortie = capturer(lycanthrope::seSeparerMeute);

        assertTrue(sortie.contains("Fenrir se sépare de "));
        assertTrue(lycanthrope.estSolitaire());
    }

    @Test
    @DisplayName("seTransforme alterne entre la forme de loup et la forme humaine")
    void testTransformation() {
        lycanthrope.seTransforme();
        assertEquals(Forme.HUMAIN, lycanthrope.getForme());
        lycanthrope.seTransforme();
        assertEquals(Forme.LOUP, lycanthrope.getForme());
    }

    @Test
    @DisplayName("afficherCarac indique les caractéristiques d'un solitaire")
    void testAfficherSolitaire() {
        String sortie = capturer(lycanthrope::afficherCarac);

        assertTrue(sortie.contains("Nom : Fenrir"));
        assertTrue(sortie.contains("Force : 8"));
        assertTrue(sortie.contains("Solitaire : Fenrir"));
    }

    @Test
    @DisplayName("afficherCarac indique la meute d'un lycanthrope qui en a une")
    void testAfficherAvecMeute() {
        Meute meute = new Meute();
        lycanthrope.setMeute(meute);

        String sortie = capturer(lycanthrope::afficherCarac);

        assertTrue(sortie.contains("Meute : " + meute));
        assertFalse(sortie.contains("Solitaire"));
    }

    @Disabled("A modifier")
    @Test
    @DisplayName("hurler et entendreHurler (à compléter) ne changent rien")
    void testHurlements() {
        //lycanthrope.hurler();
        //lycanthrope.entendreHurler();
        assertTrue(lycanthrope.estSolitaire());
        assertEquals(Forme.LOUP, lycanthrope.getForme());
    }

    @Test
    @DisplayName("Les rangs vont d'alpha à oméga avec leur lettre grecque")
    void testRangs() {
        assertEquals(24, Rang.values().length);
        assertEquals('α', Rang.ALPHA.getRang());
        assertEquals('ω', Rang.OMEGA.getRang());
    }

    @Test
    @DisplayName("Les types de hurlement sont définis")
    void testTypesHurlement() {
        assertEquals(5, TypeHurlement.values().length);
    }
}
