package batiments;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import personnages.Elfe;
import personnages.Humanoide;
import personnages.Lutin;

import static org.junit.jupiter.api.Assertions.*;
import static support.Peuplement.ouvrir;

@DisplayName("Tests unitaires pour la classe Chalet")
class ChaletTest {

    private Chalet chaletMasculin;
    private Elfe elfeMasculin;
    private Elfe elfeFeminin;

    @BeforeEach
    void setUp() {
        chaletMasculin = ouvrir(new Chalet(120, 6, "M"), Humanoide.class, Elfe.class);
        elfeMasculin = new Elfe("Bernard", "M", 350);
        elfeFeminin = new Elfe("Alabaster", "F", 300);
    }

    @Test
    @DisplayName("Le constructeur enregistre le sexe des occupants du chalet")
    void testConstructeur() {
        assertEquals("M", chaletMasculin.getSexe());
        assertEquals("F", new Chalet(120, 6, "F").getSexe());
        assertEquals(120, chaletMasculin.getSuperficie());
        assertEquals(6, chaletMasculin.getCapacite());
    }

    @Test
    @DisplayName("Un personnage autorisé et du même sexe rejoint le chalet")
    void testMemeSexe() {
        assertTrue(chaletMasculin.rejoindre(elfeMasculin));
        assertTrue(chaletMasculin.getPersonnages().contains(elfeMasculin));
        assertSame(chaletMasculin, elfeMasculin.getBatiment());
    }

    @Test
    @DisplayName("Un personnage autorisé mais de l'autre sexe est refusé")
    void testAutreSexe() {
        assertFalse(chaletMasculin.peutAccueillir(elfeFeminin));
        assertFalse(chaletMasculin.rejoindre(elfeFeminin));
        assertTrue(chaletMasculin.getPersonnages().isEmpty());
        assertNull(elfeFeminin.getBatiment());
    }

    @Test
    @DisplayName("Les règles d'accès communes s'appliquent aussi au chalet")
    void testReglesCommunes() {
        assertFalse(chaletMasculin.rejoindre(new Lutin("Fizzy", "M", 80)));
        assertTrue(chaletMasculin.getPersonnages().isEmpty());
    }

    @Test
    @DisplayName("Sans restriction définie, seul le sexe est vérifié")
    void testSansRestriction() {
        Chalet chalet = new Chalet(120, 6, "M");
        assertFalse(chalet.rejoindre(elfeFeminin));
        assertTrue(chalet.rejoindre(elfeMasculin));
    }
}
