package batiments;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import personnages.Humanoide;
import personnages.Lutin;
import personnages.Renne;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests de construction des différents bâtiments")
class ConstructionBatimentsTest {

    @Test
    @DisplayName("Atelier, Boutique et Bureau de poste sont réservés aux humanoïdes")
    void testBatimentsHumanoides() {
        assertEquals(Humanoide.class, new Atelier(400, 30).getAllowedCategory());
        assertEquals(Humanoide.class, new Boutique(100, 10).getAllowedCategory());
        assertEquals(Humanoide.class, new BureauDePoste(80, 5).getAllowedCategory());
    }

    @Test
    @DisplayName("Les autres bâtiments n'ont pas de catégorie autorisée")
    void testBatimentsSansCategorie() {
        assertNull(new AireDeJeu(200, 25).getAllowedCategory());
        assertNull(new Chalet(120, 6, "M").getAllowedCategory());
        assertNull(new Confiserie(90, 12).getAllowedCategory());
        assertNull(new Ecole(300, 40).getAllowedCategory());
        assertNull(new MaisonPN(500).getAllowedCategory());
        assertNull(new TourHorloge(50).getAllowedCategory());
        assertNull(new Reserve(60, 10).getAllowedCategory());
    }

    @Test
    @DisplayName("Chaque bâtiment garde sa superficie et sa capacité et commence propre")
    void testSuperficieCapaciteProprete() {
        Batiment[] buildings = {
                new AireDeJeu(200, 25), new Atelier(400, 30), new Boutique(100, 10),
                new BureauDePoste(80, 5), new Chalet(120, 6, "M"), new Confiserie(90, 12),
                new Ecole(300, 40), new Enclos(250, 8, Renne.class)
        };
        int[][] attendus = {{200, 25}, {400, 30}, {100, 10}, {80, 5}, {120, 6}, {90, 12}, {300, 40}, {250, 8}};
        for (int i = 0; i < buildings.length; i++) {
            assertEquals(attendus[i][0], buildings[i].getArea());
            assertEquals(attendus[i][1], buildings[i].getCapacity());
            assertEquals(Proprete.bon, buildings[i].getCleanliness());
        }
    }

    @Test
    @DisplayName("Maison du Père Noël, Tour de l'horloge et Réserve n'accueillent personne")
    void testBatimentsSansCapacite() {
        assertEquals(0, new MaisonPN(500).getCapacity());
        assertEquals(0, new TourHorloge(50).getCapacity());
        assertEquals(0, new Reserve(60, 10).getCapacity());
        assertEquals(500, new MaisonPN(500).getArea());
        assertEquals(50, new TourHorloge(50).getArea());
        assertEquals(60, new Reserve(60, 10).getArea());
    }

    @Test
    @DisplayName("L'enclos n'autorise que le type donné à sa construction")
    void testEnclosType() {
        Enclos enclos = new Enclos(250, 8, Renne.class);
        assertArrayEquals(new Class<?>[]{Renne.class}, enclos.getAllowedTypes());
        assertTrue(enclos.toString().contains("Renne"));
    }

    @Test
    @DisplayName("Un renne peut rejoindre un enclos à rennes")
    void testRenneRejointEnclos() {
        Enclos enclos = new Enclos(250, 8, Renne.class);
        assertTrue(enclos.join(new Renne("Rodolphe", "M", 5)));
    }

    @Test
    @DisplayName("Un lutin peut rejoindre un atelier")
    void testLutinRejointAtelier() {
        assertTrue(new Atelier(400, 30).join(new Lutin("Fizzy", "M", 80)));
    }
}
