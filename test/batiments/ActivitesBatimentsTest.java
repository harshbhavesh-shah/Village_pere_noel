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

    // Les personnages sont ajoutés sans setBatiment : un lutin ne peut alors pas
    // déclencher de farce aléatoire, les valeurs de magie restent prévisibles.
    private static <B extends Batiment> B peupler(B batiment, Personnage... personnages) {
        batiment.getPersonnages().addAll(List.of(personnages));
        return batiment;
    }

    @Test
    @DisplayName("Aire de jeu : les personnages se divertissent et les êtres fantastiques le sont")
    void testAireDeJeu() {
        Enfant enfant = new Enfant("Léa", "F", 8);
        Lutin lutin = new Lutin("Fizzy", "M", 80);
        Esprit esprit = new Esprit("Noël", "M", 500);
        Elfe elfe = new Elfe("Bernard", "M", 350);
        Renne renne = new Renne("Rodolphe", "M", 5);

        peupler(new AireDeJeu(200, 25), enfant, lutin, esprit, elfe, renne).executerActivites();

        assertEquals(14, enfant.getMagie());
        assertEquals(14, lutin.getMagie());
        assertEquals(12, esprit.getMagie());
        assertEquals(10, elfe.getMagie());
        assertEquals(10, renne.getMagie());
    }

    @Test
    @DisplayName("Atelier : seuls les lutins et les fées travaillent")
    void testAtelier() {
        Lutin lutin = new Lutin("Fizzy", "M", 80);
        Fee fee = new Fee("Clochette", "F", 120);
        Elfe elfe = new Elfe("Bernard", "M", 350);
        Enfant enfant = new Enfant("Léa", "F", 8);

        peupler(new Atelier(400, 30), lutin, fee, elfe, enfant).executerActivites();

        assertTrue(lutin.estAuTravail());
        assertTrue(fee.estAuTravail());
        assertFalse(elfe.estAuTravail());
        assertFalse(enfant.estAuTravail());
        assertEquals(12, lutin.getMagie());
        assertEquals(1, lutin.getFatigue());
        assertEquals(12, fee.getMagie());
        assertEquals(10, elfe.getMagie());
        assertEquals(10, enfant.getMagie());
    }

    @Test
    @DisplayName("Boutique : les personnages qui savent se divertir se divertissent")
    void testBoutique() {
        Lutin lutin = new Lutin("Fizzy", "M", 80);
        Enfant enfant = new Enfant("Léa", "F", 8);
        Elfe elfe = new Elfe("Bernard", "M", 350);

        peupler(new Boutique(100, 10), lutin, enfant, elfe).executerActivites();

        assertEquals(12, lutin.getMagie());
        assertEquals(14, enfant.getMagie());
        assertEquals(10, elfe.getMagie());
    }

    @Test
    @DisplayName("Bureau de poste : seuls les elfes travaillent")
    void testBureauDePoste() {
        Elfe elfe = new Elfe("Bernard", "M", 350);
        Lutin lutin = new Lutin("Fizzy", "M", 80);
        Enfant enfant = new Enfant("Léa", "F", 8);

        peupler(new BureauDePoste(80, 5), elfe, lutin, enfant).executerActivites();

        assertTrue(elfe.estAuTravail());
        assertFalse(lutin.estAuTravail());
        assertEquals(12, elfe.getMagie());
        assertEquals(10, lutin.getMagie());
        assertEquals(10, enfant.getMagie());
    }

    @Test
    @DisplayName("École : les êtres fantastiques exercent leur magie")
    void testEcole() {
        Fee fee = new Fee("Clochette", "F", 120);
        Esprit esprit = new Esprit("Noël", "M", 500);
        Enfant enfant = new Enfant("Léa", "F", 8);

        peupler(new Ecole(300, 40), fee, esprit, enfant).executerActivites();

        assertEquals(12, fee.getMagie());
        assertEquals(12, esprit.getMagie());
        assertEquals(10, enfant.getMagie());
    }

    @Test
    @DisplayName("Chalet : seuls les humanoïdes se reposent")
    void testChalet() {
        Elfe elfe = new Elfe("Bernard", "M", 350);
        Renne renne = new Renne("Rodolphe", "M", 5);
        elfe.augmenterFatigue(3);
        renne.augmenterFatigue(3);

        peupler(new Chalet(120, 6, "M"), elfe, renne).executerActivites();

        assertTrue(elfe.estEnRepos());
        assertEquals(1, elfe.getFatigue());
        assertFalse(renne.estEnRepos());
        assertEquals(3, renne.getFatigue());
    }

    @Test
    @DisplayName("Enclos : tous les occupants se reposent")
    void testEnclos() {
        Renne renne = new Renne("Rodolphe", "M", 5);
        Elfe elfe = new Elfe("Bernard", "M", 350);
        renne.augmenterFatigue(3);

        peupler(new Enclos(250, 8, Renne.class), renne, elfe).executerActivites();

        assertTrue(renne.estEnRepos());
        assertEquals(1, renne.getFatigue());
        assertTrue(elfe.estEnRepos());
    }

    @Test
    @DisplayName("Maison du Père Noël, Tour de l'horloge et Réserve n'ont pas d'activité")
    void testBatimentsSansActivite() {
        for (Batiment batiment : List.of(new MaisonPN(500), new TourHorloge(50), new Reserve(60, 10))) {
            Elfe elfe = new Elfe("Bernard", "M", 350);
            peupler(batiment, elfe).executerActivites();
            assertEquals(10, elfe.getMagie());
            assertEquals(0, elfe.getFatigue());
            assertFalse(elfe.estEnRepos());
        }
    }
}
