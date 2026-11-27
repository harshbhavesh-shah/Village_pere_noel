package batiments;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import personnages.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests unitaires pour la classe Batiment")
class BatimentTest {

    private Batiment batiment;
    private Elfe elfe;
    private Lutin lutin;
    private Renne renne;

    @BeforeEach
    void setUp() {
        batiment = new Batiment(150, 20, Proprete.bon);
        elfe = new Elfe("Buddy", "M", 30);
        lutin = new Lutin("Barnabé", "M", 25);
        renne = new Renne("Comète", "F", 4);
    }

    @Nested
    @DisplayName("Tests du constructeur et des getters/setters")
    class ConstructeurEtAccesseurs {

        @Test
        @DisplayName("Le constructeur initialise correctement la superficie, la capacité et la propreté")
        void testConstructeur() {
            assertEquals(150, batiment.getSuperficie());
            assertEquals(20, batiment.getCapacite());
            assertEquals(Proprete.bon, batiment.getDegreProprete());
            assertNull(batiment.getCategorieAutorise(), "categorieAutorise doit être null par défaut");
            assertNull(batiment.getTypesAutorise(), "typesAutorise doit être null par défaut");
            assertTrue(batiment.getPersonnages().isEmpty(), "personnages doit être vide par défaut");
        }

        @Test
        @DisplayName("setDegreProprete modifie le degré de propreté")
        void testSetDegreProprete() {
            batiment.setDegreProprete(Proprete.mauvais);
            assertEquals(Proprete.mauvais, batiment.getDegreProprete());

            batiment.setDegreProprete(Proprete.correct);
            assertEquals(Proprete.correct, batiment.getDegreProprete());
        }

        @Test
        @DisplayName("setCategorieAutorise modifie la catégorie autorisée")
        void testSetCategorieAutorise() {
            batiment.setCategorieAutorise(CategoriePersonnage.humanoide);
            assertEquals(CategoriePersonnage.humanoide, batiment.getCategorieAutorise());

            batiment.setCategorieAutorise(CategoriePersonnage.creature);
            assertEquals(CategoriePersonnage.creature, batiment.getCategorieAutorise());
        }

        @Test
        @DisplayName("setTypesAutorise modifie les types autorisés")
        void testSetTypesAutorise() {
            TypePersonnage[] types = {TypePersonnage.Elfe, TypePersonnage.Lutin};
            batiment.setTypesAutorise(types);
            assertArrayEquals(types, batiment.getTypesAutorise());
        }
    }

    @Nested
    @DisplayName("Tests de la méthode rejoindre(Personnage)")
    class MethodeRejoindre {

        @Test
        @DisplayName("Quand categorieAutorise est null, le personnage ne peut pas rejoindre")
        void testRejoindreAvecCategorieNull() {
            batiment.setCategorieAutorise(null);
            assertDoesNotThrow(() -> batiment.rejoindre(elfe));
            assertTrue(batiment.getPersonnages().isEmpty());
        }

        @Test
        @DisplayName("Quand la catégorie du personnage ne correspond pas, il ne peut pas rejoindre")
        void testRejoindreCategorieIncompatible() {
            batiment.setCategorieAutorise(CategoriePersonnage.creature);
            batiment.setTypesAutorise(new TypePersonnage[]{TypePersonnage.Renne});

            assertDoesNotThrow(() -> batiment.rejoindre(elfe));
            assertTrue(batiment.getPersonnages().isEmpty());
        }

        @Test
        @DisplayName("Quand la catégorie correspond mais typesAutorise est null, une NullPointerException est levée")
        void testRejoindreAvecTypesAutoriseNull() {
            batiment.setCategorieAutorise(CategoriePersonnage.humanoide);
            batiment.setTypesAutorise(null);

            assertThrows(NullPointerException.class, () -> batiment.rejoindre(elfe));
        }

        @Test
        @DisplayName("Quand typesAutorise est vide (longueur 0), le personnage ne peut pas rejoindre")
        void testRejoindreAvecTypesAutoriseVide() {
            batiment.setCategorieAutorise(CategoriePersonnage.humanoide);
            batiment.setTypesAutorise(new TypePersonnage[0]);

            assertDoesNotThrow(() -> batiment.rejoindre(elfe));
            assertTrue(batiment.getPersonnages().isEmpty());
        }

        @Test
        @DisplayName("Quand la catégorie correspond mais que le type du personnage n'est pas autorisé, il ne peut pas rejoindre")
        void testRejoindreTypeNonAutorise() {
            batiment.setCategorieAutorise(CategoriePersonnage.humanoide);
            batiment.setTypesAutorise(new TypePersonnage[]{TypePersonnage.Elfe});

            assertDoesNotThrow(() -> batiment.rejoindre(lutin));
            assertTrue(batiment.getPersonnages().isEmpty());
        }

        @Test
        @DisplayName("Quand les conditions sont réunies, le personnage autorisé rejoint avec succès")
        void testRejoindreSucces() {
            batiment.setCategorieAutorise(CategoriePersonnage.humanoide);
            batiment.setTypesAutorise(new TypePersonnage[]{TypePersonnage.Elfe, TypePersonnage.Lutin});

            batiment.rejoindre(elfe);

            List<Personnage> liste = batiment.getPersonnages();
            assertNotNull(liste);
            assertEquals(1, liste.size());
            assertTrue(liste.contains(elfe));

            batiment.rejoindre(lutin);
            assertEquals(2, liste.size());
            assertTrue(liste.contains(lutin));

            batiment.rejoindre(renne);
            assertEquals(2, liste.size(), "Le renne ne doit pas être ajouté");
            assertFalse(liste.contains(renne));
        }
    }
}
