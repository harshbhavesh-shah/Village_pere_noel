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
class TourHorlogeTest {

    private final TourHorloge horloge = new TourHorloge(20);

    @Test
    @DisplayName("Sans personnage, la magie totale est nulle")
    void testVillageVide() {
        assertEquals(0, horloge.compterMagie(List.of()));
        assertEquals(0, horloge.compterMagie(List.of(new Atelier(400, 30), horloge)));
    }

    @Test
    @DisplayName("compterMagie additionne la magie de tous les personnages")
    void testCompterMagie() {
        Elfe elfe = new Elfe("Bernard", "M", 350);
        Renne renne = new Renne("Rodolphe", "M", 5);
        elfe.augmenterMagie(5);
        List<Batiment> batiments = List.of(installer(new Atelier(400, 30), elfe), installer(new Ecole(300, 40), renne));

        assertEquals(25, horloge.compterMagie(batiments));
    }

    @Test
    @DisplayName("analyser affiche la magie totale")
    void testAnalyser() {
        List<Batiment> batiments = List.of(installer(new Ecole(300, 40), new Renne("Rodolphe", "M", 5)));

        String sortie = capturer(() -> horloge.analyser(batiments));

        assertTrue(sortie.contains("Quantité de magie : 10"));
        assertTrue(sortie.contains("Heure : "));
    }
}
