package batiments;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import personnages.Elfe;
import personnages.Renne;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static support.Console.capturer;
import static support.Peuplement.installer;

@DisplayName("Tests unitaires pour la tour de l'horloge")
class ClockTowerTest {

    private final ClockTower clockTower = new ClockTower(20);

    @Test
    @DisplayName("Sans personnage, la magie totale est nulle")
    void testVillageVide() {
        assertEquals(0, clockTower.countMagic(List.of()));
        assertEquals(0, clockTower.countMagic(List.of(new Workshop(400, 30), clockTower)));
    }

    @Test
    @DisplayName("compterMagie additionne la magie de tous les personnages")
    void testCompterMagie() {
        Elfe elfe = new Elfe("Bernard", "M", 350);
        Renne renne = new Renne("Rodolphe", "M", 5);
        elfe.increaseMagic(5);
        List<Building> buildings = List.of(installer(new Workshop(400, 30), elfe), installer(new School(300, 40), renne));

        assertEquals(25, clockTower.countMagic(buildings));
    }

    @Test
    @DisplayName("analyser affiche la magie totale")
    void testAnalyser() {
        List<Building> buildings = List.of(installer(new School(300, 40), new Renne("Rodolphe", "M", 5)));

        String sortie = capturer(() -> clockTower.analyze(buildings));

        assertTrue(sortie.contains("Quantité de magie : 10"));
        assertTrue(sortie.contains("Heure : "));
    }
}
