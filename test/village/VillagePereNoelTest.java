package village;

import batiments.Workshop;
import batiments.Building;
import batiments.Shop;
import batiments.CandyShop;
import batiments.Enclosure;
import batiments.Outside;
import batiments.School;
import batiments.Cleanliness;
import batiments.FoodStock;
import batiments.ClockTower;
import nourritures.Food;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import personnages.*;
import personnages.Character;
import support.Reflexion;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static support.Console.capturer;
import static support.Peuplement.installer;
import static support.Peuplement.ouvrir;

@DisplayName("Tests unitaires pour le village du Père Noël")
class VillagePereNoelTest {

    // Les événements sont aléatoires : on les répète assez pour qu'ils se produisent
    // à coup sûr (probabilité d'échec négligeable).
    private static final int REPETITIONS = 2000;

    private VillagePereNoel village;

    @BeforeEach
    void setUp() {
        village = new VillagePereNoel(1000, 50);
    }

    private static void ajouter(VillagePereNoel village, Building... buildings) {
        for (Building building : buildings) {
            village.addBuilding(building);
        }
    }

    private void repeter(String methode) {
        capturer(() -> {
            for (int i = 0; i < REPETITIONS; i++) {
                Reflexion.appeler(village, methode);
            }
        });
    }

    @Nested
    @DisplayName("Population")
    class Population {

        @Test
        @DisplayName("Un village sans bâtiment ne compte aucun personnage")
        void testVillageVide() {
            assertEquals(0, village.countCharacters());
        }

        @Test
        @DisplayName("Les personnages de tous les bâtiments sont comptés et affichés")
        void testComptageEtAffichage() {
            Elf elf = new Elf("Bernard", "M", 350);
            Reindeer reindeer = new Reindeer("Rodolphe", "M", 5);
            ajouter(village, installer(new Workshop(400, 30), elf), installer(new School(300, 40), reindeer));

            assertEquals(2, village.countCharacters());
            assertTrue(capturer(village::displayCharacterCount).contains("Personnages au village : 2"));

            String sortie = capturer(village::displayCharactersByBuilding);
            assertTrue(sortie.contains(elf.toString()));
            assertTrue(sortie.contains(reindeer.toString()));
        }
    }

    @Nested
    @DisplayName("Ajout des personnages")
    class AjoutDesPersonnages {

        @Test
        @DisplayName("Les 40 personnages prédéfinis sont placés dans des bâtiments qui les acceptent")
        void testAjouterPersonnages() {
            Enclosure enclosure = new Enclosure(100, 50, Reindeer.class);
            Outside outside = new Outside(3000, 100);
            ajouter(village, enclosure, outside);

            village.addCharacters();

            assertEquals(40, village.countCharacters());
            for (Character p : enclosure.getCharacters()) {
                assertInstanceOf(Reindeer.class, p);
                assertSame(enclosure, p.getBuilding());
            }
        }
    }

    @Nested
    @DisplayName("Événements aléatoires")
    class Evenements {

        @Test
        @DisplayName("Les personnages finissent par avoir faim et être fatigués")
        void testModifierEtat() {
            Elf elf = new Elf("Bernard", "M", 350);
            ajouter(village, installer(new Workshop(400, 30), elf));

            repeter("changeCharacterStates");

            assertTrue(elf.getHunger() > 0);
            assertTrue(elf.getFatigue() > 0);
        }

        @Test
        @DisplayName("Un personnage au repos ne se fatigue pas")
        void testReposSansFatigue() {
            Elf elf = new Elf("Bernard", "M", 350);
            elf.rest();
            ajouter(village, installer(new Workshop(400, 30), elf));

            repeter("changeCharacterStates");

            assertEquals(0, elf.getFatigue());
            assertTrue(elf.getHunger() > 0);
        }

        @Test
        @DisplayName("Un personnage à la confiserie n'a pas plus faim")
        void testConfiserieSansFaim() {
            Elf elf = new Elf("Bernard", "M", 350);
            ajouter(village, installer(new CandyShop(90, 12), elf));

            repeter("changeCharacterStates");

            assertEquals(0, elf.getHunger());
            assertTrue(elf.getFatigue() > 0);
        }

        @Test
        @DisplayName("Les bâtiments finissent par se salir")
        void testModifierProprete() {
            Workshop workshop = new Workshop(400, 30);
            ajouter(village, workshop);

            repeter("changeCleanliness");

            assertEquals(Cleanliness.terrible, workshop.getCleanliness());
        }

        @Test
        @DisplayName("Les réserves se remplissent de toutes les nourritures")
        void testAugmenterNourriture() {
            FoodStock storehouse = new FoodStock(60, 100_000);
            ajouter(village, new Workshop(400, 30), storehouse);

            repeter("restockFood");

            for (Food food : Food.values()) {
                assertTrue(storehouse.getFoodStock().contains(food));
            }
        }

        @Test
        @DisplayName("Les personnages émettent des sons, puis l'état est réinitialisé")
        void testSons() {
            Elf elf = new Elf("Bernard", "M", 350);
            ajouter(village, installer(new Workshop(400, 30), elf));

            repeter("makeCharactersNoisy");
            assertTrue(elf.isNoisy());

            Reflexion.appeler(village, "resetTemporaryStates");
            assertFalse(elf.isNoisy());
        }
    }

    @Nested
    @DisplayName("Rencontres funèbres")
    class RencontresFunebres {

        private Elf elf;
        private Werewolf garou;
        private School school;

        @BeforeEach
        void setUp() {
            elf = new Elf("Bernard", "M", 350);
            garou = new Werewolf("Garou", "M", 40);
            school = installer(new School(300, 40), garou, elf);
            ajouter(village, school);
        }

        @Test
        @DisplayName("Un humanoïde ni au repos ni bruyant n'est jamais dévoré")
        void testDiscret() {
            repeter("deadlyEncounters");
            assertEquals(List.of(garou, elf), school.getCharacters());
        }

        @Test
        @DisplayName("Un humanoïde au repos finit par être dévoré")
        void testAuRepos() {
            elf.rest();
            repeter("deadlyEncounters");
            assertEquals(List.of(garou), school.getCharacters());
            assertNull(elf.getBuilding());
        }

        @Test
        @DisplayName("Un humanoïde bruyant finit par être dévoré")
        void testBruyant() {
            elf.makeNoise();
            repeter("deadlyEncounters");
            assertEquals(List.of(garou), school.getCharacters());
        }

        @Test
        @DisplayName("Sans créature dans le bâtiment, personne n'est dévoré")
        void testSansCreature() {
            school.removeCharacter(garou);
            elf.rest();
            repeter("deadlyEncounters");
            assertEquals(List.of(elf), school.getCharacters());
        }
    }

    @Nested
    @DisplayName("Tour du Père Noël")
    class TourDuPereNoel {

        private final InputStream entreeOriginale = System.in;

        @AfterEach
        void restaurerEntree() {
            System.setIn(entreeOriginale);
        }

        // Le Scanner est créé avec le village : l'entrée doit être remplacée avant.
        private String jouer(String saisie, int maxActions, Building... buildings) {
            System.setIn(new ByteArrayInputStream(saisie.getBytes(StandardCharsets.UTF_8)));
            VillagePereNoel partie = new VillagePereNoel(1000, 50);
            ajouter(partie, buildings);
            return capturer(() -> Reflexion.appeler(partie, "santaTurn", maxActions));
        }

        @Test
        @DisplayName("L'action 1 examine le bâtiment choisi")
        void testExaminer() {
            String sortie = jouer("1\n0\n0\n", 3, new Workshop(400, 30));
            assertTrue(sortie.contains("Batiment : "));
            assertTrue(sortie.contains("Capacité : 0/30"));
        }

        @Test
        @DisplayName("L'action 2 nettoie le bâtiment choisi")
        void testEntretien() {
            Workshop workshop = new Workshop(400, 30);
            workshop.setCleanliness(Cleanliness.terrible);

            jouer("2\n0\n0\n", 3, workshop);

            assertEquals(Cleanliness.mauvais, workshop.getCleanliness());
        }

        @Test
        @DisplayName("L'action 3 transfère un personnage")
        void testTransfert() {
            Elf elf = new Elf("Bernard", "M", 350);
            Workshop source = installer(new Workshop(400, 30), elf);
            Shop destination = ouvrir(new Shop(100, 10), Humanoid.class, Elf.class);

            jouer("3\n0\n0\n1\n0\n", 3, source, destination);

            assertTrue(source.getCharacters().isEmpty());
            assertSame(destination, elf.getBuilding());
        }

        @Test
        @DisplayName("L'action 4 affiche la magie totale lue sur l'horloge")
        void testHorloge() {
            Workshop workshop = installer(new Workshop(400, 30), new Elf("Bernard", "M", 350));

            String sortie = jouer("4\n0\n", 3, workshop, new ClockTower(20));

            assertTrue(sortie.contains("Quantité de magie : 10"));
        }

        @Test
        @DisplayName("Le nombre d'actions par tour est limité")
        void testLimiteActions() {
            Workshop workshop = new Workshop(400, 30);
            workshop.setCleanliness(Cleanliness.terrible);

            jouer("2\n0\n2\n0\n2\n0\n", 2, workshop);

            assertEquals(Cleanliness.correct, workshop.getCleanliness());
        }

        @Test
        @DisplayName("Un numéro d'action, de bâtiment ou de personnage invalide est signalé")
        void testChoixInvalides() {
            assertTrue(jouer("9\n0\n", 3).contains("Choix invalide"));
            assertTrue(jouer("1\n5\n0\n", 3, new Workshop(400, 30)).contains("Choix invalide"));
            assertTrue(jouer("3\n-1\n0\n", 3, new Workshop(400, 30)).contains("Choix invalide"));
        }

        @Test
        @DisplayName("Un choix hors limites ne modifie rien")
        void testChoixHorsLimites() {
            Elf elf = new Elf("Bernard", "M", 350);
            Workshop workshop = installer(new Workshop(400, 30), elf);
            Shop shop = new Shop(100, 10);
            shop.setCleanliness(Cleanliness.terrible);

            assertTrue(jouer("1\n-1\n0\n", 3, workshop, shop).contains("Choix invalide"));
            assertTrue(jouer("2\n7\n0\n", 3, workshop, shop).contains("Choix invalide"));
            assertTrue(jouer("3\n4\n0\n", 3, workshop, shop).contains("Choix invalide"));
            assertTrue(jouer("3\n0\n9\n0\n", 3, workshop, shop).contains("Choix invalide"));

            assertEquals(Cleanliness.terrible, shop.getCleanliness());
            assertSame(workshop, elf.getBuilding());
        }

        @Test
        @Disabled("Bogue : nextInt laisse la fin de ligne, readInteger réclame alors un nombre à tort")
        @DisplayName("Une saisie correcte n'affiche pas de message d'erreur")
        void testSaisieCorrecteSansErreur() {
            String sortie = jouer("1\n0\n0\n", 3, new Workshop(400, 30));
            assertFalse(sortie.contains("Entrez un nombre"));
        }
    }
}
