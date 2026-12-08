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

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests unitaires pour la classe Batiment")
class BatimentTest {

    private Batiment batiment;
    private Elfe elfe;
    private Lutin lutin;
    private Renne renne;

    @SafeVarargs
    private static Class<? extends Personnage>[] types(Class<? extends Personnage>... types) {
        return types;
    }

    private static Batiment nouveauBatiment() {
        return new Batiment(150, 20, Proprete.bon) {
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
        batiment = nouveauBatiment();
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
        }

        @Test
        @DisplayName("Par défaut, aucune catégorie ni aucun type n'est autorisé")
        void testRestrictionsParDefaut() {
            assertNull(batiment.getCategorieAutorise());
            assertNull(batiment.getTypesAutorise());
        }

        @Test
        @DisplayName("setDegreProprete modifie le degré de propreté")
        void testSetDegreProprete() {
            batiment.setDegreProprete(Proprete.mauvais);
            assertEquals(Proprete.mauvais, batiment.getDegreProprete());
        }

        @Test
        @DisplayName("setCategorieAutorise modifie la catégorie autorisée")
        void testSetCategorieAutorise() {
            batiment.setCategorieAutorise(Humanoide.class);
            assertEquals(Humanoide.class, batiment.getCategorieAutorise());
        }

        @Test
        @DisplayName("setTypesAutorise modifie les types autorisés")
        void testSetTypesAutorise() {
            Class<? extends Personnage>[] autorises = types(Elfe.class, Lutin.class);
            batiment.setTypesAutorise(autorises);
            assertArrayEquals(autorises, batiment.getTypesAutorise());
        }

        @Test
        @DisplayName("Un nouveau bâtiment a une liste de personnages vide")
        void testListeVideParDefaut() {
            assertNotNull(batiment.getPersonnages());
            assertTrue(batiment.getPersonnages().isEmpty());
        }
    }

    @Nested
    @DisplayName("Méthode rejoindre(Personnage)")
    class MethodeRejoindre {

        @Test
        @DisplayName("Sans catégorie autorisée, seul le type est vérifié")
        void testSansCategorie() {
            batiment.setTypesAutorise(types(Elfe.class));
            assertTrue(batiment.rejoindre(elfe));
            assertFalse(batiment.rejoindre(lutin));
        }

        @Test
        @DisplayName("Un personnage dont la classe et le type sont autorisés rejoint le bâtiment")
        void testRejoindreAutorise() {
            batiment.setCategorieAutorise(Elfe.class);
            batiment.setTypesAutorise(types(Elfe.class));
            batiment.rejoindre(elfe);
            assertEquals(1, batiment.getPersonnages().size());
            assertTrue(batiment.getPersonnages().contains(elfe));
        }

        @Test
        @DisplayName("Un personnage d'une autre catégorie est refusé")
        void testCategorieDifferente() {
            batiment.setCategorieAutorise(Elfe.class);
            batiment.setTypesAutorise(types(Elfe.class, Renne.class));
            batiment.rejoindre(renne);
            assertTrue(batiment.getPersonnages().isEmpty());
        }

        @Test
        @DisplayName("Un personnage de la bonne catégorie mais d'un type non autorisé est refusé")
        void testTypeNonAutorise() {
            batiment.setCategorieAutorise(Lutin.class);
            batiment.setTypesAutorise(types(Elfe.class));
            batiment.rejoindre(lutin);
            assertTrue(batiment.getPersonnages().isEmpty());
        }

        @Test
        @DisplayName("Avec une liste de types vide, seule la catégorie est vérifiée")
        void testTypesVides() {
            batiment.setCategorieAutorise(Elfe.class);
            batiment.setTypesAutorise(types());
            assertTrue(batiment.rejoindre(elfe));
            assertFalse(batiment.rejoindre(lutin));
        }

        @Test
        @DisplayName("Sans aucune restriction, tout personnage peut rejoindre")
        void testSansRestriction() {
            assertTrue(batiment.rejoindre(elfe));
            assertTrue(batiment.rejoindre(renne));
        }

        @Test
        @DisplayName("Un refus affiche un message d'erreur et n'ajoute pas le personnage")
        void testMessageDeRefus() {
            batiment.setCategorieAutorise(Humanoide.class);

            String erreurs = erreursDe(() -> assertFalse(batiment.rejoindre(renne)));

            assertTrue(erreurs.contains("Erreur: " + renne + " ne peut rejoindre "));
            assertTrue(batiment.getPersonnages().isEmpty());
            assertNull(renne.getBatiment());
        }

        @Test
        @DisplayName("Une entrée acceptée n'affiche aucune erreur")
        void testSansMessage() {
            assertEquals("", erreursDe(() -> assertTrue(batiment.rejoindre(elfe))));
        }

        @Test
        @DisplayName("Un elfe rejoint un bâtiment réservé aux humanoïdes")
        void testCategorieParente() {
            batiment.setCategorieAutorise(Humanoide.class);
            batiment.setTypesAutorise(types(Elfe.class));
            batiment.rejoindre(elfe);
            assertTrue(batiment.getPersonnages().contains(elfe));
        }
    }
}
