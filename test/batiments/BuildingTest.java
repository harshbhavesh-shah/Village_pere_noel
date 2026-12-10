package batiments;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import personnages.Elfe;
import personnages.Humanoide;
import personnages.Lutin;
import personnages.Personnage;
import personnages.Renne;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static support.Peuplement.ouvrir;

@DisplayName("Tests unitaires pour la classe Batiment")
class BuildingTest {

    private Building building;
    private Elfe elfe;
    private Lutin lutin;
    private Renne renne;

    private static Building nouveauBatiment(int capacity) {
        return new Building(150, capacity, Cleanliness.bon) {
            @Override
            public void runActivities() {
            }
        };
    }

    private static String erreursDe(Runnable action) {
        PrintStream sortieOriginale = System.err;
        ByteArrayOutputStream tampon = new ByteArrayOutputStream();
        System.setErr(new PrintStream(tampon, true, StandardCharsets.UTF_8));
        try {
            action.run();
        } finally {
            System.setErr(sortieOriginale);
        }
        return tampon.toString(StandardCharsets.UTF_8);
    }

    @BeforeEach
    void setUp() {
        building = nouveauBatiment(20);
        elfe = new Elfe("Buddy", "M", 30);
        lutin = new Lutin("Barnabé", "M", 25);
        renne = new Renne("Comète", "F", 4);
    }

    @Nested
    @DisplayName("Constructeur et accesseurs")
    class ConstructeurEtAccesseurs {

        @Test
        @DisplayName("Le constructeur initialise la superficie, la capacité et la propreté")
        void testConstructeur() {
            assertEquals(150, building.getArea());
            assertEquals(20, building.getCapacity());
            assertEquals(Cleanliness.bon, building.getCleanliness());
            assertTrue(building.getCharacters().isEmpty());
        }

        @Test
        @DisplayName("Par défaut, aucune catégorie ni aucun type n'est autorisé")
        void testRestrictionsParDefaut() {
            assertNull(building.getAllowedCategory());
            assertNull(building.getAllowedTypes());
        }

        @Test
        @DisplayName("Les setters modifient la propreté, la catégorie et les types")
        void testSetters() {
            building.setCleanliness(Cleanliness.mauvais);
            ouvrir(building, Humanoide.class, Elfe.class, Lutin.class);

            assertEquals(Cleanliness.mauvais, building.getCleanliness());
            assertEquals(Humanoide.class, building.getAllowedCategory());
            assertArrayEquals(new Class<?>[]{Elfe.class, Lutin.class}, building.getAllowedTypes());
        }
    }

    @Nested
    @DisplayName("Méthodes peutAccueillir et rejoindre")
    class Acces {

        private void assertRefuse(Personnage p) {
            assertFalse(building.canAccept(p));
            assertFalse(building.join(p));
            assertFalse(building.getCharacters().contains(p));
            assertNull(p.getBuilding());
        }

        @Test
        @DisplayName("Un personnage autorisé rejoint le bâtiment et le connaît")
        void testRejoindreAutorise() {
            ouvrir(building, Humanoide.class, Elfe.class);

            assertTrue(building.canAccept(elfe));
            assertTrue(building.join(elfe));
            assertEquals(List.of(elfe), building.getCharacters());
            assertSame(building, elfe.getBuilding());
        }

        @Test
        @DisplayName("Sans catégorie autorisée, seul le type est vérifié")
        void testSansCategorie() {
            ouvrir(building, null, Elfe.class);
            assertRefuse(lutin);
            assertTrue(building.join(elfe));
        }

        @Test
        @DisplayName("Sans types autorisés, seule la catégorie est vérifiée")
        void testSansTypes() {
            building.setAllowedCategory(Humanoide.class);
            assertRefuse(renne);
            assertTrue(building.join(elfe));
        }

        @Test
        @DisplayName("Une liste de types vide ne restreint pas les types")
        void testTypesVides() {
            ouvrir(building, Humanoide.class);
            assertTrue(building.join(elfe));
            assertTrue(building.join(lutin));
        }

        @Test
        @DisplayName("Sans aucune restriction, tout personnage peut rejoindre")
        void testSansRestriction() {
            assertTrue(building.join(elfe));
            assertTrue(building.join(renne));
        }

        @Test
        @DisplayName("Un refus affiche un message d'erreur")
        void testMessageDeRefus() {
            building.setAllowedCategory(Humanoide.class);

            String erreurs = erreursDe(() -> assertRefuse(renne));

            assertTrue(erreurs.contains("Erreur: " + renne + " ne peut rejoindre "));
        }

        @Test
        @DisplayName("Une entrée acceptée n'affiche aucune erreur")
        void testSansMessage() {
            assertEquals("", erreursDe(() -> assertTrue(building.join(elfe))));
        }

        @Test
        @DisplayName("Un personnage d'une autre catégorie est refusé")
        void testCategorieDifferente() {
            ouvrir(building, Humanoide.class, Elfe.class, Renne.class);
            assertRefuse(renne);
        }

        @Test
        @DisplayName("Un personnage d'un type non autorisé est refusé")
        void testTypeNonAutorise() {
            ouvrir(building, Humanoide.class, Elfe.class);
            assertRefuse(lutin);
        }

        @Test
        @DisplayName("Un personnage déjà présent n'est pas ajouté deux fois")
        void testDoublon() {
            ouvrir(building, Humanoide.class, Elfe.class);
            building.join(elfe);

            assertFalse(building.join(elfe));
            assertEquals(1, building.getCharacters().size());
        }

        @Test
        @DisplayName("Un bâtiment plein refuse les nouveaux arrivants")
        void testCapacite() {
            building = ouvrir(nouveauBatiment(1), Humanoide.class, Elfe.class, Lutin.class);
            building.join(elfe);

            assertRefuse(lutin);
            assertEquals(1, building.getCharacters().size());
        }
    }

    @Nested
    @DisplayName("Méthode retirerPersonnage")
    class Retrait {

        @Test
        @DisplayName("Le personnage retiré n'a plus de bâtiment")
        void testRetrait() {
            ouvrir(building, Humanoide.class, Elfe.class);
            building.join(elfe);

            building.removeCharacter(elfe);

            assertTrue(building.getCharacters().isEmpty());
            assertNull(elfe.getBuilding());
        }

        @Test
        @DisplayName("Retirer un absent ne modifie pas son bâtiment")
        void testRetraitAbsent() {
            Building autre = ouvrir(nouveauBatiment(5), Humanoide.class, Elfe.class);
            autre.join(elfe);

            building.removeCharacter(elfe);

            assertSame(autre, elfe.getBuilding());
        }

        @Test
        @DisplayName("Le retrait d'un ancien bâtiment conserve le bâtiment actuel")
        void testRetraitAncienBatiment() {
            Building nouveau = nouveauBatiment(5);
            building.getCharacters().add(elfe);
            elfe.setBuilding(nouveau);

            building.removeCharacter(elfe);

            assertTrue(building.getCharacters().isEmpty());
            assertSame(nouveau, elfe.getBuilding());
        }
    }

    @Nested
    @DisplayName("Propreté et entretien")
    class Entretien {

        @Test
        @DisplayName("augmenterSalete baisse la propreté d'un niveau")
        void testSalir() {
            building.makeDirtier();
            assertEquals(Cleanliness.correct, building.getCleanliness());
        }

        @Test
        @DisplayName("Un bâtiment vide est nettoyé d'un niveau")
        void testEntretien() {
            building.setCleanliness(Cleanliness.terrible);

            assertTrue(building.getCleaned());
            assertEquals(Cleanliness.mauvais, building.getCleanliness());
        }

        @Test
        @DisplayName("Un bâtiment occupé n'est pas nettoyé")
        void testOccupe() {
            building.setCleanliness(Cleanliness.mauvais);
            building.getCharacters().add(elfe);

            assertFalse(building.getCleaned());
            assertEquals(Cleanliness.mauvais, building.getCleanliness());
        }

        @Test
        @DisplayName("Un bâtiment à la propreté excellente n'a pas besoin d'entretien")
        void testDejaPropre() {
            building.setCleanliness(Cleanliness.excellent);

            assertFalse(building.getCleaned());
            assertEquals(Cleanliness.excellent, building.getCleanliness());
        }
    }

    @Test
    @DisplayName("Chaque bâtiment reçoit un identifiant différent")
    void testIdentifiantsUniques() {
        Building autre = nouveauBatiment(5);
        assertNotEquals(building.getId(), autre.getId());
        assertTrue(building.toString().contains("(" + building.getId() + ")"));
    }
}
