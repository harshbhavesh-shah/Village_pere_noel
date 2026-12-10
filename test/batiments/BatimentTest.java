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
class BatimentTest {

    private Batiment batiment;
    private Elfe elfe;
    private Lutin lutin;
    private Renne renne;

    private static Batiment nouveauBatiment(int capacite) {
        return new Batiment(150, capacite, Proprete.bon) {
            @Override
            public void executerActivites() {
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
        batiment = nouveauBatiment(20);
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
            assertEquals(150, batiment.getSuperficie());
            assertEquals(20, batiment.getCapacite());
            assertEquals(Proprete.bon, batiment.getDegreProprete());
            assertTrue(batiment.getPersonnages().isEmpty());
        }

        @Test
        @DisplayName("Par défaut, aucune catégorie ni aucun type n'est autorisé")
        void testRestrictionsParDefaut() {
            assertNull(batiment.getCategorieAutorise());
            assertNull(batiment.getTypesAutorise());
        }

        @Test
        @DisplayName("Les setters modifient la propreté, la catégorie et les types")
        void testSetters() {
            batiment.setDegreProprete(Proprete.mauvais);
            ouvrir(batiment, Humanoide.class, Elfe.class, Lutin.class);

            assertEquals(Proprete.mauvais, batiment.getDegreProprete());
            assertEquals(Humanoide.class, batiment.getCategorieAutorise());
            assertArrayEquals(new Class<?>[]{Elfe.class, Lutin.class}, batiment.getTypesAutorise());
        }
    }

    @Nested
    @DisplayName("Méthodes peutAccueillir et rejoindre")
    class Acces {

        private void assertRefuse(Personnage p) {
            assertFalse(batiment.peutAccueillir(p));
            assertFalse(batiment.rejoindre(p));
            assertFalse(batiment.getPersonnages().contains(p));
            assertNull(p.getBatiment());
        }

        @Test
        @DisplayName("Un personnage autorisé rejoint le bâtiment et le connaît")
        void testRejoindreAutorise() {
            ouvrir(batiment, Humanoide.class, Elfe.class);

            assertTrue(batiment.peutAccueillir(elfe));
            assertTrue(batiment.rejoindre(elfe));
            assertEquals(List.of(elfe), batiment.getPersonnages());
            assertSame(batiment, elfe.getBatiment());
        }

        @Test
        @DisplayName("Sans catégorie autorisée, seul le type est vérifié")
        void testSansCategorie() {
            ouvrir(batiment, null, Elfe.class);
            assertRefuse(lutin);
            assertTrue(batiment.rejoindre(elfe));
        }

        @Test
        @DisplayName("Sans types autorisés, seule la catégorie est vérifiée")
        void testSansTypes() {
            batiment.setCategorieAutorise(Humanoide.class);
            assertRefuse(renne);
            assertTrue(batiment.rejoindre(elfe));
        }

        @Test
        @DisplayName("Une liste de types vide ne restreint pas les types")
        void testTypesVides() {
            ouvrir(batiment, Humanoide.class);
            assertTrue(batiment.rejoindre(elfe));
            assertTrue(batiment.rejoindre(lutin));
        }

        @Test
        @DisplayName("Sans aucune restriction, tout personnage peut rejoindre")
        void testSansRestriction() {
            assertTrue(batiment.rejoindre(elfe));
            assertTrue(batiment.rejoindre(renne));
        }

        @Test
        @DisplayName("Un refus affiche un message d'erreur")
        void testMessageDeRefus() {
            batiment.setCategorieAutorise(Humanoide.class);

            String erreurs = erreursDe(() -> assertRefuse(renne));

            assertTrue(erreurs.contains("Erreur: " + renne + " ne peut rejoindre "));
        }

        @Test
        @DisplayName("Une entrée acceptée n'affiche aucune erreur")
        void testSansMessage() {
            assertEquals("", erreursDe(() -> assertTrue(batiment.rejoindre(elfe))));
        }

        @Test
        @DisplayName("Un personnage d'une autre catégorie est refusé")
        void testCategorieDifferente() {
            ouvrir(batiment, Humanoide.class, Elfe.class, Renne.class);
            assertRefuse(renne);
        }

        @Test
        @DisplayName("Un personnage d'un type non autorisé est refusé")
        void testTypeNonAutorise() {
            ouvrir(batiment, Humanoide.class, Elfe.class);
            assertRefuse(lutin);
        }

        @Test
        @DisplayName("Un personnage déjà présent n'est pas ajouté deux fois")
        void testDoublon() {
            ouvrir(batiment, Humanoide.class, Elfe.class);
            batiment.rejoindre(elfe);

            assertFalse(batiment.rejoindre(elfe));
            assertEquals(1, batiment.getPersonnages().size());
        }

        @Test
        @DisplayName("Un bâtiment plein refuse les nouveaux arrivants")
        void testCapacite() {
            batiment = ouvrir(nouveauBatiment(1), Humanoide.class, Elfe.class, Lutin.class);
            batiment.rejoindre(elfe);

            assertRefuse(lutin);
            assertEquals(1, batiment.getPersonnages().size());
        }
    }

    @Nested
    @DisplayName("Méthode retirerPersonnage")
    class Retrait {

        @Test
        @DisplayName("Le personnage retiré n'a plus de bâtiment")
        void testRetrait() {
            ouvrir(batiment, Humanoide.class, Elfe.class);
            batiment.rejoindre(elfe);

            batiment.retirerPersonnage(elfe);

            assertTrue(batiment.getPersonnages().isEmpty());
            assertNull(elfe.getBatiment());
        }

        @Test
        @DisplayName("Retirer un absent ne modifie pas son bâtiment")
        void testRetraitAbsent() {
            Batiment autre = ouvrir(nouveauBatiment(5), Humanoide.class, Elfe.class);
            autre.rejoindre(elfe);

            batiment.retirerPersonnage(elfe);

            assertSame(autre, elfe.getBatiment());
        }

        @Test
        @DisplayName("Le retrait d'un ancien bâtiment conserve le bâtiment actuel")
        void testRetraitAncienBatiment() {
            Batiment nouveau = nouveauBatiment(5);
            batiment.getPersonnages().add(elfe);
            elfe.setBatiment(nouveau);

            batiment.retirerPersonnage(elfe);

            assertTrue(batiment.getPersonnages().isEmpty());
            assertSame(nouveau, elfe.getBatiment());
        }
    }

    @Nested
    @DisplayName("Propreté et entretien")
    class Entretien {

        @Test
        @DisplayName("augmenterSalete baisse la propreté d'un niveau")
        void testSalir() {
            batiment.augmenterSalete();
            assertEquals(Proprete.correct, batiment.getDegreProprete());
        }

        @Test
        @DisplayName("Un bâtiment vide est nettoyé d'un niveau")
        void testEntretien() {
            batiment.setDegreProprete(Proprete.terrible);

            assertTrue(batiment.seEntretenir());
            assertEquals(Proprete.mauvais, batiment.getDegreProprete());
        }

        @Test
        @DisplayName("Un bâtiment occupé n'est pas nettoyé")
        void testOccupe() {
            batiment.setDegreProprete(Proprete.mauvais);
            batiment.getPersonnages().add(elfe);

            assertFalse(batiment.seEntretenir());
            assertEquals(Proprete.mauvais, batiment.getDegreProprete());
        }

        @Test
        @DisplayName("Un bâtiment à la propreté excellente n'a pas besoin d'entretien")
        void testDejaPropre() {
            batiment.setDegreProprete(Proprete.excellent);

            assertFalse(batiment.seEntretenir());
            assertEquals(Proprete.excellent, batiment.getDegreProprete());
        }
    }

    @Test
    @DisplayName("Chaque bâtiment reçoit un identifiant différent")
    void testIdentifiantsUniques() {
        Batiment autre = nouveauBatiment(5);
        assertNotEquals(batiment.getId(), autre.getId());
        assertTrue(batiment.toString().contains("(" + batiment.getId() + ")"));
    }
}
