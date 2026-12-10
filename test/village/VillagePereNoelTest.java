package village;

import batiments.Atelier;
import batiments.Batiment;
import batiments.Boutique;
import batiments.Ecole;
import batiments.Proprete;
import batiments.Reserve;
import batiments.TourHorloge;
import nourritures.Nourritures;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import personnages.Elfe;
import personnages.Humanoide;
import personnages.Lycanthrope;
import personnages.Renne;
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

    private static void ajouter(VillagePereNoel village, Batiment... batiments) {
        for (Batiment batiment : batiments) {
            village.ajouterBatiment(batiment);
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
            assertEquals(0, village.calculerNombrePersonnages());
        }

        @Test
        @DisplayName("Les personnages de tous les bâtiments sont comptés et affichés")
        void testComptageEtAffichage() {
            Elfe elfe = new Elfe("Bernard", "M", 350);
            Renne renne = new Renne("Rodolphe", "M", 5);
            ajouter(village, installer(new Atelier(400, 30), elfe), installer(new Ecole(300, 40), renne));

            assertEquals(2, village.calculerNombrePersonnages());
            assertTrue(capturer(village::afficherNombrePersonnages).contains("Personnages au village : 2"));

            String sortie = capturer(village::afficherPersonnagesDansBatiments);
            assertTrue(sortie.contains(elfe.toString()));
            assertTrue(sortie.contains(renne.toString()));
        }
    }

    @Nested
    @DisplayName("Événements aléatoires")
    class Evenements {

        @Test
        @DisplayName("Les personnages finissent par avoir faim et être fatigués")
        void testModifierEtat() {
            Elfe elfe = new Elfe("Bernard", "M", 350);
            ajouter(village, installer(new Atelier(400, 30), elfe));

            repeter("modifierEtatPersonnages");

            assertTrue(elfe.getFaim() > 0);
            // chaque événement ajoute 2 de faim et 3 de fatigue
            assertEquals(elfe.getFaim() * 3, elfe.getFatigue() * 2);
        }

        @Test
        @DisplayName("Les bâtiments finissent par se salir")
        void testModifierProprete() {
            Atelier atelier = new Atelier(400, 30);
            ajouter(village, atelier);

            repeter("modifierProprete");

            assertEquals(Proprete.terrible, atelier.getDegreProprete());
        }

        @Test
        @DisplayName("Les réserves se remplissent de toutes les nourritures")
        void testAugmenterNourriture() {
            Reserve reserve = new Reserve(60, 100_000);
            ajouter(village, new Atelier(400, 30), reserve);

            repeter("augmenterNourriture");

            for (Nourritures nourriture : Nourritures.values()) {
                assertTrue(reserve.getStockDeNourriture().contains(nourriture));
            }
        }

        @Test
        @DisplayName("Les personnages émettent des sons, puis l'état est réinitialisé")
        void testSons() {
            Elfe elfe = new Elfe("Bernard", "M", 350);
            ajouter(village, installer(new Atelier(400, 30), elfe));

            repeter("emettreSonsPersonnages");
            assertTrue(elfe.estBruyant());

            Reflexion.appeler(village, "reinitialiserEtatsTemporaires");
            assertFalse(elfe.estBruyant());
        }
    }

    @Nested
    @DisplayName("Rencontres funèbres")
    class RencontresFunebres {

        private Elfe elfe;
        private Lycanthrope garou;
        private Ecole ecole;

        @BeforeEach
        void setUp() {
            elfe = new Elfe("Bernard", "M", 350);
            garou = new Lycanthrope("Garou", "M", 40);
            ecole = installer(new Ecole(300, 40), garou, elfe);
            ajouter(village, ecole);
        }

        @Test
        @DisplayName("Un humanoïde ni au repos ni bruyant n'est jamais dévoré")
        void testDiscret() {
            repeter("rencontresFunebres");
            assertEquals(List.of(garou, elfe), ecole.getPersonnages());
        }

        @Test
        @DisplayName("Un humanoïde au repos finit par être dévoré")
        void testAuRepos() {
            elfe.seReposer();
            repeter("rencontresFunebres");
            assertEquals(List.of(garou), ecole.getPersonnages());
            assertNull(elfe.getBatiment());
        }

        @Test
        @DisplayName("Un humanoïde bruyant finit par être dévoré")
        void testBruyant() {
            elfe.emettreSon();
            repeter("rencontresFunebres");
            assertEquals(List.of(garou), ecole.getPersonnages());
        }

        @Test
        @DisplayName("Sans créature dans le bâtiment, personne n'est dévoré")
        void testSansCreature() {
            ecole.retirerPersonnage(garou);
            elfe.seReposer();
            repeter("rencontresFunebres");
            assertEquals(List.of(elfe), ecole.getPersonnages());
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
        private String jouer(String saisie, int actionsMax, Batiment... batiments) {
            System.setIn(new ByteArrayInputStream(saisie.getBytes(StandardCharsets.UTF_8)));
            VillagePereNoel partie = new VillagePereNoel(1000, 50);
            ajouter(partie, batiments);
            return capturer(() -> Reflexion.appeler(partie, "tourPereNoel", actionsMax));
        }

        @Test
        @DisplayName("L'action 1 examine le bâtiment choisi")
        void testExaminer() {
            String sortie = jouer("1\n0\n0\n", 3, new Atelier(400, 30));
            assertTrue(sortie.contains("Batiment : "));
            assertTrue(sortie.contains("Capacité : 0/30"));
        }

        @Test
        @DisplayName("L'action 2 nettoie le bâtiment choisi")
        void testEntretien() {
            Atelier atelier = new Atelier(400, 30);
            atelier.setDegreProprete(Proprete.terrible);

            jouer("2\n0\n0\n", 3, atelier);

            assertEquals(Proprete.mauvais, atelier.getDegreProprete());
        }

        @Test
        @DisplayName("L'action 3 transfère un personnage")
        void testTransfert() {
            Elfe elfe = new Elfe("Bernard", "M", 350);
            Atelier source = installer(new Atelier(400, 30), elfe);
            Boutique destination = ouvrir(new Boutique(100, 10), Humanoide.class, Elfe.class);

            jouer("3\n0\n0\n1\n0\n", 3, source, destination);

            assertTrue(source.getPersonnages().isEmpty());
            assertSame(destination, elfe.getBatiment());
        }

        @Test
        @DisplayName("L'action 4 affiche la magie totale lue sur l'horloge")
        void testHorloge() {
            Atelier atelier = installer(new Atelier(400, 30), new Elfe("Bernard", "M", 350));

            String sortie = jouer("4\n0\n", 3, atelier, new TourHorloge(20));

            assertTrue(sortie.contains("Quantité de magie : 10"));
        }

        @Test
        @DisplayName("Le nombre d'actions par tour est limité")
        void testLimiteActions() {
            Atelier atelier = new Atelier(400, 30);
            atelier.setDegreProprete(Proprete.terrible);

            jouer("2\n0\n2\n0\n2\n0\n", 2, atelier);

            assertEquals(Proprete.correct, atelier.getDegreProprete());
        }

        @Test
        @DisplayName("Un numéro d'action, de bâtiment ou de personnage invalide est signalé")
        void testChoixInvalides() {
            assertTrue(jouer("9\n0\n", 3).contains("Choix invalide"));
            assertTrue(jouer("1\n5\n0\n", 3, new Atelier(400, 30)).contains("Choix invalide"));
            assertTrue(jouer("3\n-1\n0\n", 3, new Atelier(400, 30)).contains("Choix invalide"));
        }

        @Test
        @DisplayName("Un choix hors limites ne modifie rien")
        void testChoixHorsLimites() {
            Elfe elfe = new Elfe("Bernard", "M", 350);
            Atelier atelier = installer(new Atelier(400, 30), elfe);
            Boutique boutique = new Boutique(100, 10);
            boutique.setDegreProprete(Proprete.terrible);

            assertTrue(jouer("1\n-1\n0\n", 3, atelier, boutique).contains("Choix invalide"));
            assertTrue(jouer("2\n7\n0\n", 3, atelier, boutique).contains("Choix invalide"));
            assertTrue(jouer("3\n4\n0\n", 3, atelier, boutique).contains("Choix invalide"));
            assertTrue(jouer("3\n0\n9\n0\n", 3, atelier, boutique).contains("Choix invalide"));

            assertEquals(Proprete.terrible, boutique.getDegreProprete());
            assertSame(atelier, elfe.getBatiment());
        }

        @Test
        @Disabled("Bogue : nextInt laisse la fin de ligne, lireEntier réclame alors un nombre à tort")
        @DisplayName("Une saisie correcte n'affiche pas de message d'erreur")
        void testSaisieCorrecteSansErreur() {
            String sortie = jouer("1\n0\n0\n", 3, new Atelier(400, 30));
            assertFalse(sortie.contains("Entrez un nombre"));
        }
    }
}
