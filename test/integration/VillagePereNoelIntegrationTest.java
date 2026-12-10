package integration;

import batiments.Playground;
import batiments.Workshop;
import batiments.PostOffice;
import batiments.Cottage;
import batiments.CandyShop;
import batiments.School;
import batiments.Cleanliness;
import batiments.FoodStock;
import nourritures.Nourritures;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import personnages.Elfe;
import personnages.Enfant;
import personnages.Fee;
import personnages.Humanoide;
import personnages.Lutin;
import village.PereNoel;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static support.Console.capturer;
import static support.Peuplement.ouvrir;

@DisplayName("Tests d'intégration du Village du Père Noël")
class VillagePereNoelIntegrationTest {

    @Test
    @DisplayName("Une journée de travail : les travailleurs ne sont plus sensibles aux farces")
    void scenarioJourneeDeTravail() {
        Lutin fizzy = new Lutin("Fizzy", "M", 80);
        Fee clochette = new Fee("Clochette", "F", 120);
        Elfe bernard = new Elfe("Bernard", "M", 350);

        Workshop workshop = ouvrir(new Workshop(400, 30), Humanoide.class, Lutin.class, Fee.class);
        PostOffice postOffice = ouvrir(new PostOffice(80, 5), Humanoide.class, Elfe.class);
        assertTrue(workshop.join(fizzy));
        assertTrue(workshop.join(clochette));
        assertTrue(postOffice.join(bernard));

        workshop.runActivities();
        postOffice.runActivities();

        for (Humanoide travailleur : List.<Humanoide>of(fizzy, clochette, bernard)) {
            assertTrue(travailleur.isWorking());
            travailleur.perceivePrank();
            assertEquals(12, travailleur.getMagic());
        }
    }

    @Test
    @DisplayName("Une journée de loisirs : les enfants gagnent deux fois plus de magie")
    void scenarioJourneeDeLoisirs() {
        Enfant lea = new Enfant("Léa", "F", 8);
        Lutin fizzy = new Lutin("Fizzy", "M", 80);
        Fee clochette = new Fee("Clochette", "F", 120);

        // ajout direct, sans setBuilding, pour éviter les farces aléatoires du lutin
        Playground playground = new Playground(200, 25);
        School school = new School(300, 40);
        playground.getCharacters().addAll(List.of(lea, fizzy));
        school.getCharacters().addAll(List.of(clochette, fizzy));

        playground.runActivities();
        school.runActivities();
        lea.perceivePrank();

        assertEquals(18, lea.getMagic());
        assertEquals(16, fizzy.getMagic());
        assertEquals(12, clochette.getMagic());
    }

    @Test
    @DisplayName("Un elfe travaille, mange à la confiserie puis dort au chalet ; l'atelier est nettoyé")
    void scenarioJourneeComplete() {
        PereNoel santa = PereNoel.getInstance();
        Elfe bernard = new Elfe("Bernard", "M", 350);
        FoodStock storehouse = new FoodStock(60, 4);
        storehouse.increaseStock(Nourritures.GRUAU, 4);

        PostOffice postOffice = ouvrir(new PostOffice(80, 5), Humanoide.class, Elfe.class);
        CandyShop sweetShop = ouvrir(new CandyShop(90, 12, storehouse), Humanoide.class, Elfe.class);
        Cottage cottage = ouvrir(new Cottage(120, 6, "M"), Humanoide.class, Elfe.class);

        postOffice.join(bernard);
        postOffice.runActivities();
        postOffice.makeDirtier();
        bernard.increaseHunger(2);

        capturer(() -> santa.transferCharacter(bernard, postOffice, sweetShop));
        sweetShop.runActivities();
        capturer(() -> santa.requestCleaning(postOffice));
        santa.transferCharacter(bernard, sweetShop, cottage);
        cottage.runActivities();

        assertEquals(Cleanliness.bon, postOffice.getCleanliness());
        assertEquals(0, bernard.getHunger());
        assertEquals(3, storehouse.getFoodStock().size());
        assertSame(cottage, bernard.getBuilding());
        assertTrue(sweetShop.getCharacters().isEmpty());
        assertTrue(bernard.isResting());
    }
}
