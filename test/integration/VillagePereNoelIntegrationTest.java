package integration;

import batiments.AireDeJeu;
import batiments.Atelier;
import batiments.BureauDePoste;
import batiments.Chalet;
import batiments.Confiserie;
import batiments.Ecole;
import batiments.Proprete;
import batiments.Reserve;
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

        Atelier atelier = ouvrir(new Atelier(400, 30), Humanoide.class, Lutin.class, Fee.class);
        BureauDePoste poste = ouvrir(new BureauDePoste(80, 5), Humanoide.class, Elfe.class);
        assertTrue(atelier.rejoindre(fizzy));
        assertTrue(atelier.rejoindre(clochette));
        assertTrue(poste.rejoindre(bernard));

        atelier.executerActivites();
        poste.executerActivites();

        for (Humanoide travailleur : List.<Humanoide>of(fizzy, clochette, bernard)) {
            assertTrue(travailleur.estAuTravail());
            travailleur.percevoirFarce();
            assertEquals(12, travailleur.getMagie());
        }
    }

    @Test
    @DisplayName("Une journée de loisirs : les enfants gagnent deux fois plus de magie")
    void scenarioJourneeDeLoisirs() {
        Enfant lea = new Enfant("Léa", "F", 8);
        Lutin fizzy = new Lutin("Fizzy", "M", 80);
        Fee clochette = new Fee("Clochette", "F", 120);

        // ajout direct, sans setBatiment, pour éviter les farces aléatoires du lutin
        AireDeJeu aire = new AireDeJeu(200, 25);
        Ecole ecole = new Ecole(300, 40);
        aire.getPersonnages().addAll(List.of(lea, fizzy));
        ecole.getPersonnages().addAll(List.of(clochette, fizzy));

        aire.executerActivites();
        ecole.executerActivites();
        lea.percevoirFarce();

        assertEquals(18, lea.getMagie());
        assertEquals(16, fizzy.getMagie());
        assertEquals(12, clochette.getMagie());
    }

    @Test
    @DisplayName("Un elfe travaille, mange à la confiserie puis dort au chalet ; l'atelier est nettoyé")
    void scenarioJourneeComplete() {
        PereNoel pereNoel = PereNoel.getInstance();
        Elfe bernard = new Elfe("Bernard", "M", 350);
        Reserve reserve = new Reserve(60, 4);
        reserve.augmenterReserve(Nourritures.GRUAU, 4);

        BureauDePoste poste = ouvrir(new BureauDePoste(80, 5), Humanoide.class, Elfe.class);
        Confiserie confiserie = ouvrir(new Confiserie(90, 12, reserve), Humanoide.class, Elfe.class);
        Chalet chalet = ouvrir(new Chalet(120, 6, "M"), Humanoide.class, Elfe.class);

        poste.rejoindre(bernard);
        poste.executerActivites();
        poste.augmenterSalete();
        bernard.augmenterFaim(2);

        capturer(() -> pereNoel.transfererPersonnage(bernard, poste, confiserie));
        confiserie.executerActivites();
        capturer(() -> pereNoel.demanderEntretien(poste));
        pereNoel.transfererPersonnage(bernard, confiserie, chalet);
        chalet.executerActivites();

        assertEquals(Proprete.bon, poste.getDegreProprete());
        assertEquals(0, bernard.getFaim());
        assertEquals(3, reserve.getStockDeNourriture().size());
        assertSame(chalet, bernard.getBatiment());
        assertTrue(confiserie.getPersonnages().isEmpty());
        assertTrue(bernard.estEnRepos());
    }
}
