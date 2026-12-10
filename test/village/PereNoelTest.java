package village;

import batiments.Atelier;
import batiments.Boutique;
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

    private final PereNoel pereNoel = PereNoel.getInstance();

    @Test
    @DisplayName("Il n'existe qu'un seul Père Noël")
    void testSingleton() {
        assertSame(PereNoel.getInstance(), PereNoel.getInstance());
    }

    @Test
    @DisplayName("examinerBatiment décrit le bâtiment et ses personnages")
    void testExaminer() {
        Elfe elfe = new Elfe("Bernard", "M", 350);
        Atelier atelier = installer(new Atelier(400, 30), elfe);

        String description = pereNoel.examinerBatiment(atelier);

        assertTrue(description.contains("Batiment : " + atelier));
        assertTrue(description.contains("Capacité : 1/30"));
        assertTrue(description.contains(elfe.toString()));
        assertTrue(description.contains("Bernard, 350 ans, M"));
    }

    @Test
    @DisplayName("demanderEntretien nettoie un bâtiment vide")
    void testEntretien() {
        Atelier atelier = new Atelier(400, 30);
        atelier.setDegreProprete(Proprete.mauvais);
        String[] reponse = new String[1];

        capturer(() -> reponse[0] = pereNoel.demanderEntretien(atelier));

        assertEquals(Proprete.correct, atelier.getDegreProprete());
        assertFalse(reponse[0].contains("n'est pas sale"));
    }

    @Test
    @DisplayName("demanderEntretien ne nettoie pas un bâtiment occupé")
    void testEntretienImpossible() {
        Atelier atelier = installer(new Atelier(400, 30), new Elfe("Bernard", "M", 350));
        atelier.setDegreProprete(Proprete.mauvais);
        String[] reponse = new String[1];

        capturer(() -> reponse[0] = pereNoel.demanderEntretien(atelier));

        assertEquals(Proprete.mauvais, atelier.getDegreProprete());
        assertTrue(reponse[0].contains("n'est pas sale"));
    }

    @Test
    @DisplayName("transfererPersonnage déplace un personnage accepté par la destination")
    void testTransfert() {
        Elfe elfe = new Elfe("Bernard", "M", 350);
        Atelier source = installer(new Atelier(400, 30), elfe);
        Boutique destination = ouvrir(new Boutique(100, 10), Humanoide.class, Elfe.class);

        pereNoel.transfererPersonnage(elfe, source, destination);

        assertTrue(source.getPersonnages().isEmpty());
        assertTrue(destination.getPersonnages().contains(elfe));
        assertSame(destination, elfe.getBatiment());
    }

    @Test
    @DisplayName("Un transfert refusé laisse le personnage où il est")
    void testTransfertRefuse() {
        Elfe elfe = new Elfe("Bernard", "M", 350);
        Atelier source = installer(new Atelier(400, 30), elfe);
        // la boutique n'admet que les fées : le transfert de l'elfe doit être refusé
        Boutique destination = ouvrir(new Boutique(100, 10), Humanoide.class, Fee.class);

        String sortie = capturer(() -> pereNoel.transfererPersonnage(elfe, source, destination));

        assertTrue(source.getPersonnages().contains(elfe));
        assertTrue(destination.getPersonnages().isEmpty());
        assertSame(source, elfe.getBatiment());
        assertTrue(sortie.contains("interdit"));
    }
}
