package batiments;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import personnages.Humanoid;
import personnages.Imp;
import personnages.Reindeer;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests de construction des différents bâtiments")
class BuildingCreationTest {

    @Test
    @DisplayName("Atelier, Boutique et Bureau de poste sont réservés aux humanoïdes")
    void testBatimentsHumanoides() {
        assertEquals(Humanoid.class, new Workshop(400, 30).getAllowedCategory());
        assertEquals(Humanoid.class, new Shop(100, 10).getAllowedCategory());
        assertEquals(Humanoid.class, new PostOffice(80, 5).getAllowedCategory());
    }

    @Test
    @DisplayName("Les autres bâtiments n'ont pas de catégorie autorisée")
    void testBatimentsSansCategorie() {
        assertNull(new Playground(200, 25).getAllowedCategory());
        assertNull(new Cottage(120, 6, "M").getAllowedCategory());
        assertNull(new CandyShop(90, 12).getAllowedCategory());
        assertNull(new School(300, 40).getAllowedCategory());
        assertNull(new SantaHouse(500).getAllowedCategory());
        assertNull(new ClockTower(50).getAllowedCategory());
        assertNull(new FoodStock(60, 10).getAllowedCategory());
    }

    @Test
    @DisplayName("Chaque bâtiment garde sa superficie et sa capacité et commence propre")
    void testSuperficieCapaciteProprete() {
        Building[] buildings = {
                new Playground(200, 25), new Workshop(400, 30), new Shop(100, 10),
                new PostOffice(80, 5), new Cottage(120, 6, "M"), new CandyShop(90, 12),
                new School(300, 40), new Enclosure(250, 8, Reindeer.class)
        };
        int[][] attendus = {{200, 25}, {400, 30}, {100, 10}, {80, 5}, {120, 6}, {90, 12}, {300, 40}, {250, 8}};
        for (int i = 0; i < buildings.length; i++) {
            assertEquals(attendus[i][0], buildings[i].getArea());
            assertEquals(attendus[i][1], buildings[i].getCapacity());
            assertEquals(Cleanliness.bon, buildings[i].getCleanliness());
        }
    }

    @Test
    @DisplayName("Maison du Père Noël, Tour de l'horloge et Réserve n'accueillent personne")
    void testBatimentsSansCapacite() {
        assertEquals(0, new SantaHouse(500).getCapacity());
        assertEquals(0, new ClockTower(50).getCapacity());
        assertEquals(0, new FoodStock(60, 10).getCapacity());
        assertEquals(500, new SantaHouse(500).getArea());
        assertEquals(50, new ClockTower(50).getArea());
        assertEquals(60, new FoodStock(60, 10).getArea());
    }

    @Disabled
    @Test
    @DisplayName("L'enclos n'autorise que le type donné à sa construction")
    void testEnclosType() {
        Enclosure enclosure = new Enclosure(250, 8, Reindeer.class);
        assertArrayEquals(new Class<?>[]{Reindeer.class}, enclosure.getAllowedTypes());
        assertTrue(enclosure.toString().contains("Renne"));
    }

    @Test
    @DisplayName("Un renne peut rejoindre un enclos à rennes")
    void testRenneRejointEnclos() {
        Enclosure enclosure = new Enclosure(250, 8, Reindeer.class);
        assertTrue(enclosure.join(new Reindeer("Rodolphe", "M", 5)));
    }

    @Test
    @DisplayName("Un lutin peut rejoindre un atelier")
    void testLutinRejointAtelier() {
        assertTrue(new Workshop(400, 30).join(new Imp("Fizzy", "M", 80)));
    }
}
