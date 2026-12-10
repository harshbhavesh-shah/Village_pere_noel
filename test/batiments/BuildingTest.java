package batiments;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import personnages.*;
import personnages.Character;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static support.Peuplement.ouvrir;

@DisplayName("Tests unitaires pour la classe Batiment")
class BuildingTest {

    private Building building;
    private Elf elf;
    private Imp imp;
    private Reindeer reindeer;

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
        elf = new Elf("Buddy", "M", 30);
        imp = new Imp("Barnabé", "M", 25);
        reindeer = new Reindeer("Comète", "F", 4);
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
            ouvrir(building, Humanoid.class, Elf.class, Imp.class);

            assertEquals(Cleanliness.mauvais, building.getCleanliness());
            assertEquals(Humanoid.class, building.getAllowedCategory());
            assertArrayEquals(new Class<?>[]{Elf.class, Imp.class}, building.getAllowedTypes());
        }
    }

    @Nested
    @DisplayName("Méthodes peutAccueillir et rejoindre")
    class Acces {

        private void assertRefuse(Character p) {
            assertFalse(building.canAccept(p));
            assertFalse(building.join(p));
            assertFalse(building.getCharacters().contains(p));
            assertNull(p.getBuilding());
        }

        @Test
        @DisplayName("Un personnage autorisé rejoint le bâtiment et le connaît")
        void testRejoindreAutorise() {
            ouvrir(building, Humanoid.class, Elf.class);

            assertTrue(building.canAccept(elf));
            assertTrue(building.join(elf));
            assertEquals(List.of(elf), building.getCharacters());
            assertSame(building, elf.getBuilding());
        }

        @Test
        @DisplayName("Sans catégorie autorisée, seul le type est vérifié")
        void testSansCategorie() {
            ouvrir(building, null, Elf.class);
            assertRefuse(imp);
            assertTrue(building.join(elf));
        }

        @Test
        @DisplayName("Sans types autorisés, seule la catégorie est vérifiée")
        void testSansTypes() {
            building.setAllowedCategory(Humanoid.class);
            assertRefuse(reindeer);
            assertTrue(building.join(elf));
        }

        @Test
        @DisplayName("Une liste de types vide ne restreint pas les types")
        void testTypesVides() {
            ouvrir(building, Humanoid.class);
            assertTrue(building.join(elf));
            assertTrue(building.join(imp));
        }

        @Test
        @DisplayName("Sans aucune restriction, tout personnage peut rejoindre")
        void testSansRestriction() {
            assertTrue(building.join(elf));
            assertTrue(building.join(reindeer));
        }

        @Test
        @DisplayName("Un refus affiche un message d'erreur")
        void testMessageDeRefus() {
            building.setAllowedCategory(Humanoid.class);

            String erreurs = erreursDe(() -> assertRefuse(reindeer));

            assertTrue(erreurs.contains("Erreur: " + reindeer + " ne peut rejoindre "));
        }

        @Test
        @DisplayName("Une entrée acceptée n'affiche aucune erreur")
        void testSansMessage() {
            assertEquals("", erreursDe(() -> assertTrue(building.join(elf))));
        }

        @Test
        @DisplayName("Un personnage d'une autre catégorie est refusé")
        void testCategorieDifferente() {
            ouvrir(building, Humanoid.class, Elf.class, Reindeer.class);
            assertRefuse(reindeer);
        }

        @Test
        @DisplayName("Un personnage d'un type non autorisé est refusé")
        void testTypeNonAutorise() {
            ouvrir(building, Humanoid.class, Elf.class);
            assertRefuse(imp);
        }

        @Test
        @DisplayName("Un personnage déjà présent n'est pas ajouté deux fois")
        void testDoublon() {
            ouvrir(building, Humanoid.class, Elf.class);
            building.join(elf);

            assertFalse(building.join(elf));
            assertEquals(1, building.getCharacters().size());
        }

        @Test
        @DisplayName("Un bâtiment plein refuse les nouveaux arrivants")
        void testCapacite() {
            building = ouvrir(nouveauBatiment(1), Humanoid.class, Elf.class, Imp.class);
            building.join(elf);

            assertRefuse(imp);
            assertEquals(1, building.getCharacters().size());
        }
    }

    @Nested
    @DisplayName("Méthode retirerPersonnage")
    class Retrait {

        @Test
        @DisplayName("Le personnage retiré n'a plus de bâtiment")
        void testRetrait() {
            ouvrir(building, Humanoid.class, Elf.class);
            building.join(elf);

            building.removeCharacter(elf);

            assertTrue(building.getCharacters().isEmpty());
            assertNull(elf.getBuilding());
        }

        @Test
        @DisplayName("Retirer un absent ne modifie pas son bâtiment")
        void testRetraitAbsent() {
            Building autre = ouvrir(nouveauBatiment(5), Humanoid.class, Elf.class);
            autre.join(elf);

            building.removeCharacter(elf);

            assertSame(autre, elf.getBuilding());
        }

        @Test
        @DisplayName("Le retrait d'un ancien bâtiment conserve le bâtiment actuel")
        void testRetraitAncienBatiment() {
            Building nouveau = nouveauBatiment(5);
            building.getCharacters().add(elf);
            elf.setBuilding(nouveau);

            building.removeCharacter(elf);

            assertTrue(building.getCharacters().isEmpty());
            assertSame(nouveau, elf.getBuilding());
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
            building.getCharacters().add(elf);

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
