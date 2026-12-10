package batiments;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import personnages.Elfe;
import personnages.Enfant;
import personnages.Esprit;
import personnages.Fee;
import personnages.Lutin;
import personnages.Personnage;
import personnages.Renne;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests de la méthode executerActivites de chaque bâtiment")
class ActivitesBatimentsTest {

    // Les personnages sont ajoutés sans setBuilding : un lutin ne peut alors pas
    // déclencher de farce aléatoire, les valeurs de magie restent prévisibles.
    private static <B extends Building> B peupler(B building, Personnage... characters) {
        building.getCharacters().addAll(List.of(characters));
        return building;
    }

    @Test
    @DisplayName("Aire de jeu : les personnages se divertissent et les êtres fantastiques le sont")
    void testAireDeJeu() {
        Enfant enfant = new Enfant("Léa", "F", 8);
        Lutin lutin = new Lutin("Fizzy", "M", 80);
        Esprit esprit = new Esprit("Noël", "M", 500);
        Elfe elfe = new Elfe("Bernard", "M", 350);
        Renne renne = new Renne("Rodolphe", "M", 5);

        peupler(new Playground(200, 25), enfant, lutin, esprit, elfe, renne).runActivities();

        assertEquals(14, enfant.getMagic());
        assertEquals(14, lutin.getMagic());
        assertEquals(12, esprit.getMagic());
        assertEquals(10, elfe.getMagic());
        assertEquals(10, renne.getMagic());
    }

    @Test
    @DisplayName("Atelier : seuls les lutins et les fées travaillent")
    void testAtelier() {
        Lutin lutin = new Lutin("Fizzy", "M", 80);
        Fee fee = new Fee("Clochette", "F", 120);
        Elfe elfe = new Elfe("Bernard", "M", 350);
        Enfant enfant = new Enfant("Léa", "F", 8);

        peupler(new Workshop(400, 30), lutin, fee, elfe, enfant).runActivities();

        assertTrue(lutin.isWorking());
        assertTrue(fee.isWorking());
        assertFalse(elfe.isWorking());
        assertFalse(enfant.isWorking());
        assertEquals(12, lutin.getMagic());
        assertEquals(1, lutin.getFatigue());
        assertEquals(12, fee.getMagic());
        assertEquals(10, elfe.getMagic());
        assertEquals(10, enfant.getMagic());
    }

    @Test
    @DisplayName("Boutique : les personnages qui savent se divertir se divertissent")
    void testBoutique() {
        Lutin lutin = new Lutin("Fizzy", "M", 80);
        Enfant enfant = new Enfant("Léa", "F", 8);
        Elfe elfe = new Elfe("Bernard", "M", 350);

        peupler(new Shop(100, 10), lutin, enfant, elfe).runActivities();

        assertEquals(12, lutin.getMagic());
        assertEquals(14, enfant.getMagic());
        assertEquals(10, elfe.getMagic());
    }

    @Test
    @DisplayName("Bureau de poste : seuls les elfes travaillent")
    void testBureauDePoste() {
        Elfe elfe = new Elfe("Bernard", "M", 350);
        Lutin lutin = new Lutin("Fizzy", "M", 80);
        Enfant enfant = new Enfant("Léa", "F", 8);

        peupler(new PostOffice(80, 5), elfe, lutin, enfant).runActivities();

        assertTrue(elfe.isWorking());
        assertFalse(lutin.isWorking());
        assertEquals(12, elfe.getMagic());
        assertEquals(10, lutin.getMagic());
        assertEquals(10, enfant.getMagic());
    }

    @Test
    @DisplayName("École : les êtres fantastiques exercent leur magie")
    void testEcole() {
        Fee fee = new Fee("Clochette", "F", 120);
        Esprit esprit = new Esprit("Noël", "M", 500);
        Enfant enfant = new Enfant("Léa", "F", 8);

        peupler(new School(300, 40), fee, esprit, enfant).runActivities();

        assertEquals(12, fee.getMagic());
        assertEquals(12, esprit.getMagic());
        assertEquals(10, enfant.getMagic());
    }

    @Test
    @DisplayName("Chalet : seuls les humanoïdes se reposent")
    void testChalet() {
        Elfe elfe = new Elfe("Bernard", "M", 350);
        Renne renne = new Renne("Rodolphe", "M", 5);
        elfe.increaseFatigue(3);
        renne.increaseFatigue(3);

        peupler(new Cottage(120, 6, "M"), elfe, renne).runActivities();

        assertTrue(elfe.isResting());
        assertEquals(1, elfe.getFatigue());
        assertFalse(renne.isResting());
        assertEquals(3, renne.getFatigue());
    }

    @Test
    @DisplayName("Enclos : tous les occupants se reposent")
    void testEnclos() {
        Renne renne = new Renne("Rodolphe", "M", 5);
        Elfe elfe = new Elfe("Bernard", "M", 350);
        renne.increaseFatigue(3);

        peupler(new Enclosure(250, 8, Renne.class), renne, elfe).runActivities();

        assertTrue(renne.isResting());
        assertEquals(1, renne.getFatigue());
        assertTrue(elfe.isResting());
    }

    @Test
    @DisplayName("Maison du Père Noël, Tour de l'horloge et Réserve n'ont pas d'activité")
    void testBatimentsSansActivite() {
        for (Building building : List.of(new SantaHouse(500), new ClockTower(50), new FoodStock(60, 10))) {
            Elfe elfe = new Elfe("Bernard", "M", 350);
            peupler(building, elfe).runActivities();
            assertEquals(10, elfe.getMagic());
            assertEquals(0, elfe.getFatigue());
            assertFalse(elfe.isResting());
        }
    }
}
