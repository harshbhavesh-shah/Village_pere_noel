package batiments;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import personnages.*;
import personnages.Character;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests de la méthode executerActivites de chaque bâtiment")
class BuildingActivitiesTest {

    // Les personnages sont ajoutés sans setBuilding : un lutin ne peut alors pas
    // déclencher de farce aléatoire, les valeurs de magie restent prévisibles.
    private static <B extends Building> B peupler(B building, Character... characters) {
        building.getCharacters().addAll(List.of(characters));
        return building;
    }

    @Test
    @DisplayName("Aire de jeu : les personnages se divertissent et les êtres fantastiques le sont")
    void testAireDeJeu() {
        Children children = new Children("Léa", "F", 8);
        Imp imp = new Imp("Fizzy", "M", 80);
        Spirit spirit = new Spirit("Noël", "M", 500);
        Elf elf = new Elf("Bernard", "M", 350);
        Reindeer reindeer = new Reindeer("Rodolphe", "M", 5);

        peupler(new Playground(200, 25), children, imp, spirit, elf, reindeer).runActivities();

        assertEquals(14, children.getMagic());
        assertEquals(14, imp.getMagic());
        assertEquals(12, spirit.getMagic());
        assertEquals(10, elf.getMagic());
        assertEquals(10, reindeer.getMagic());
    }

    @Test
    @DisplayName("Atelier : seuls les lutins et les fées travaillent")
    void testAtelier() {
        Imp imp = new Imp("Fizzy", "M", 80);
        Fairy fairy = new Fairy("Clochette", "F", 120);
        Elf elf = new Elf("Bernard", "M", 350);
        Children children = new Children("Léa", "F", 8);

        peupler(new Workshop(400, 30), imp, fairy, elf, children).runActivities();

        assertTrue(imp.isWorking());
        assertTrue(fairy.isWorking());
        assertFalse(elf.isWorking());
        assertFalse(children.isWorking());
        assertEquals(12, imp.getMagic());
        assertEquals(1, imp.getFatigue());
        assertEquals(12, fairy.getMagic());
        assertEquals(10, elf.getMagic());
        assertEquals(10, children.getMagic());
    }

    @Test
    @DisplayName("Boutique : les personnages qui savent se divertir se divertissent")
    void testBoutique() {
        Imp imp = new Imp("Fizzy", "M", 80);
        Children children = new Children("Léa", "F", 8);
        Elf elf = new Elf("Bernard", "M", 350);

        peupler(new Shop(100, 10), imp, children, elf).runActivities();

        assertEquals(12, imp.getMagic());
        assertEquals(14, children.getMagic());
        assertEquals(10, elf.getMagic());
    }

    @Test
    @DisplayName("Bureau de poste : seuls les elfes travaillent")
    void testBureauDePoste() {
        Elf elf = new Elf("Bernard", "M", 350);
        Imp imp = new Imp("Fizzy", "M", 80);
        Children children = new Children("Léa", "F", 8);

        peupler(new PostOffice(80, 5), elf, imp, children).runActivities();

        assertTrue(elf.isWorking());
        assertFalse(imp.isWorking());
        assertEquals(12, elf.getMagic());
        assertEquals(10, imp.getMagic());
        assertEquals(10, children.getMagic());
    }

    @Test
    @DisplayName("École : les êtres fantastiques exercent leur magie")
    void testEcole() {
        Fairy fairy = new Fairy("Clochette", "F", 120);
        Spirit spirit = new Spirit("Noël", "M", 500);
        Children children = new Children("Léa", "F", 8);

        peupler(new School(300, 40), fairy, spirit, children).runActivities();

        assertEquals(12, fairy.getMagic());
        assertEquals(12, spirit.getMagic());
        assertEquals(10, children.getMagic());
    }

    @Test
    @DisplayName("Chalet : seuls les humanoïdes se reposent")
    void testChalet() {
        Elf elf = new Elf("Bernard", "M", 350);
        Reindeer reindeer = new Reindeer("Rodolphe", "M", 5);
        elf.increaseFatigue(3);
        reindeer.increaseFatigue(3);

        peupler(new Cottage(120, 6, "M"), elf, reindeer).runActivities();

        assertTrue(elf.isResting());
        assertEquals(1, elf.getFatigue());
        assertFalse(reindeer.isResting());
        assertEquals(3, reindeer.getFatigue());
    }

    @Test
    @DisplayName("Enclos : tous les occupants se reposent")
    void testEnclos() {
        Reindeer reindeer = new Reindeer("Rodolphe", "M", 5);
        Elf elf = new Elf("Bernard", "M", 350);
        reindeer.increaseFatigue(3);

        peupler(new Enclosure(250, 8, Reindeer.class), reindeer, elf).runActivities();

        assertTrue(reindeer.isResting());
        assertEquals(1, reindeer.getFatigue());
        assertTrue(elf.isResting());
    }

    @Test
    @DisplayName("Maison du Père Noël, Tour de l'horloge et Réserve n'ont pas d'activité")
    void testBatimentsSansActivite() {
        for (Building building : List.of(new SantaHouse(500), new ClockTower(50), new FoodStock(60, 10))) {
            Elf elf = new Elf("Bernard", "M", 350);
            peupler(building, elf).runActivities();
            assertEquals(10, elf.getMagic());
            assertEquals(0, elf.getFatigue());
            assertFalse(elf.isResting());
        }
    }
}
