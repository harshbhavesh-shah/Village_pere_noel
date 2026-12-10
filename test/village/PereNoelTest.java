package village;

import batiments.Atelier;
import batiments.Boutique;
import batiments.Exterieur;
import batiments.Proprete;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import personnages.Elfe;
import personnages.Fee;
import personnages.Humanoide;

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
        Elfe elfe = new Elfe("Bernard", "M", 350);
        Atelier workshop = installer(new Atelier(400, 30), elfe);

        String description = santa.examineBuilding(workshop);

        assertTrue(description.contains("Batiment : " + workshop));
        assertTrue(description.contains("Capacité : 1/30"));
        assertTrue(description.contains(elfe.toString()));
        assertTrue(description.contains("Bernard, 350 ans, M"));
    }

    @Test
    @DisplayName("demanderEntretien nettoie un bâtiment vide")
    void testEntretien() {
        Atelier workshop = new Atelier(400, 30);
        workshop.setCleanliness(Proprete.mauvais);
        String[] reponse = new String[1];

        capturer(() -> reponse[0] = santa.requestCleaning(workshop));

        assertEquals(Proprete.correct, workshop.getCleanliness());
        assertFalse(reponse[0].contains("n'est pas sale"));
    }

    @Test
    @DisplayName("demanderEntretien ne nettoie pas un bâtiment occupé")
    void testEntretienImpossible() {
        Atelier workshop = installer(new Atelier(400, 30), new Elfe("Bernard", "M", 350));
        workshop.setCleanliness(Proprete.mauvais);
        String[] reponse = new String[1];

        capturer(() -> reponse[0] = santa.requestCleaning(workshop));

        assertEquals(Proprete.mauvais, workshop.getCleanliness());
        assertTrue(reponse[0].contains("n'est pas sale"));
    }

    @Test
    @DisplayName("transfererPersonnage déplace un personnage accepté par la destination")
    void testTransfert() {
        Elfe elfe = new Elfe("Bernard", "M", 350);
        Atelier source = installer(new Atelier(400, 30), elfe);
        Boutique destination = ouvrir(new Boutique(100, 10), Humanoide.class, Elfe.class);

        santa.transferCharacter(elfe, source, destination);

        assertTrue(source.getCharacters().isEmpty());
        assertTrue(destination.getCharacters().contains(elfe));
        assertSame(destination, elfe.getBuilding());
    }

    @Test
    @DisplayName("Un transfert refusé laisse le personnage où il est")
    void testTransfertRefuse() {
        Elfe elfe = new Elfe("Bernard", "M", 350);
        Atelier source = installer(new Atelier(400, 30), elfe);
        // la boutique n'admet que les fées : le transfert de l'elfe doit être refusé
        Boutique destination = ouvrir(new Boutique(100, 10), Humanoide.class, Fee.class);

        String sortie = capturer(() -> santa.transferCharacter(elfe, source, destination));

        assertTrue(source.getCharacters().contains(elfe));
        assertTrue(destination.getCharacters().isEmpty());
        assertSame(source, elfe.getBuilding());
        assertTrue(sortie.contains("interdit"));
    }

    @Test
    @DisplayName("L'extérieur ne peut pas être nettoyé")
    void testEntretienExterieur() {
        Exterieur exterieur = new Exterieur(3000, 100);
        exterieur.setCleanliness(Proprete.mauvais);

        assertTrue(santa.requestCleaning(exterieur).contains("ne peut pas se nettoyer"));
        assertEquals(Proprete.mauvais, exterieur.getCleanliness());
    }
}
