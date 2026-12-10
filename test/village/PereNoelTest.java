package village;

import batiments.Workshop;
import batiments.Shop;
import batiments.Outside;
import batiments.Cleanliness;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import personnages.Elf;
import personnages.Fairy;
import personnages.Humanoid;

import static org.junit.jupiter.api.Assertions.*;
import static support.Console.capturer;
import static support.Peuplement.installer;
import static support.Peuplement.ouvrir;

@DisplayName("Tests unitaires pour le Père Noël")
class PereNoelTest {

    private final PereNoel santa = PereNoel.getInstance();

    @Test
    @DisplayName("Il n'existe qu'un seul Père Noël")
    void testSingleton() {
        assertSame(PereNoel.getInstance(), PereNoel.getInstance());
    }

    @Test
    @DisplayName("examinerBatiment décrit le bâtiment et ses personnages")
    void testExaminer() {
        Elf elf = new Elf("Bernard", "M", 350);
        Workshop workshop = installer(new Workshop(400, 30), elf);

        String description = santa.examineBuilding(workshop);

        assertTrue(description.contains("Batiment : " + workshop));
        assertTrue(description.contains("Capacité : 1/30"));
        assertTrue(description.contains(elf.toString()));
        assertTrue(description.contains("Bernard, 350 ans, M"));
    }

    @Test
    @DisplayName("demanderEntretien nettoie un bâtiment vide")
    void testEntretien() {
        Workshop workshop = new Workshop(400, 30);
        workshop.setCleanliness(Cleanliness.mauvais);
        String[] reponse = new String[1];

        capturer(() -> reponse[0] = santa.requestCleaning(workshop));

        assertEquals(Cleanliness.correct, workshop.getCleanliness());
        assertFalse(reponse[0].contains("n'est pas sale"));
    }

    @Test
    @DisplayName("demanderEntretien ne nettoie pas un bâtiment occupé")
    void testEntretienImpossible() {
        Workshop workshop = installer(new Workshop(400, 30), new Elf("Bernard", "M", 350));
        workshop.setCleanliness(Cleanliness.mauvais);
        String[] reponse = new String[1];

        capturer(() -> reponse[0] = santa.requestCleaning(workshop));

        assertEquals(Cleanliness.mauvais, workshop.getCleanliness());
        assertTrue(reponse[0].contains("n'est pas sale"));
    }

    @Test
    @DisplayName("transfererPersonnage déplace un personnage accepté par la destination")
    void testTransfert() {
        Elf elf = new Elf("Bernard", "M", 350);
        Workshop source = installer(new Workshop(400, 30), elf);
        Shop destination = ouvrir(new Shop(100, 10), Humanoid.class, Elf.class);

        santa.transferCharacter(elf, source, destination);

        assertTrue(source.getCharacters().isEmpty());
        assertTrue(destination.getCharacters().contains(elf));
        assertSame(destination, elf.getBuilding());
    }

    @Test
    @DisplayName("Un transfert refusé laisse le personnage où il est")
    void testTransfertRefuse() {
        Elf elf = new Elf("Bernard", "M", 350);
        Workshop source = installer(new Workshop(400, 30), elf);
        // la boutique n'admet que les fées : le transfert de l'elfe doit être refusé
        Shop destination = ouvrir(new Shop(100, 10), Humanoid.class, Fairy.class);

        String sortie = capturer(() -> santa.transferCharacter(elf, source, destination));

        assertTrue(source.getCharacters().contains(elf));
        assertTrue(destination.getCharacters().isEmpty());
        assertSame(source, elf.getBuilding());
        assertTrue(sortie.contains("interdit"));
    }

    @Test
    @DisplayName("L'extérieur ne peut pas être nettoyé")
    void testEntretienExterieur() {
        Outside outside = new Outside(3000, 100);
        outside.setCleanliness(Cleanliness.mauvais);

        assertTrue(santa.requestCleaning(outside).contains("ne peut pas se nettoyer"));
        assertEquals(Cleanliness.mauvais, outside.getCleanliness());
    }
}
