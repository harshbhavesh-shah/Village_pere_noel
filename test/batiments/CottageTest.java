package batiments;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import personnages.Elf;
import personnages.Humanoid;
import personnages.Imp;

import static org.junit.jupiter.api.Assertions.*;
import static support.Peuplement.ouvrir;

@DisplayName("Tests unitaires pour la classe Chalet")
class CottageTest {

    private Cottage maleCottage;
    private Elf elfMasculin;
    private Elf elfFeminin;

    @BeforeEach
    void setUp() {
        maleCottage = ouvrir(new Cottage(120, 6, "M"), Humanoid.class, Elf.class);
        elfMasculin = new Elf("Bernard", "M", 350);
        elfFeminin = new Elf("Alabaster", "F", 300);
    }

    @Test
    @DisplayName("Le constructeur enregistre le sexe des occupants du chalet")
    void testConstructeur() {
        assertEquals("M", maleCottage.getSex());
        assertEquals("F", new Cottage(120, 6, "F").getSex());
        assertEquals(120, maleCottage.getArea());
        assertEquals(6, maleCottage.getCapacity());
    }

    @Test
    @DisplayName("Un personnage autorisé et du même sexe rejoint le chalet")
    void testMemeSexe() {
        assertTrue(maleCottage.join(elfMasculin));
        assertTrue(maleCottage.getCharacters().contains(elfMasculin));
        assertSame(maleCottage, elfMasculin.getBuilding());
    }

    @Test
    @DisplayName("Un personnage autorisé mais de l'autre sexe est refusé")
    void testAutreSexe() {
        assertFalse(maleCottage.canAccept(elfFeminin));
        assertFalse(maleCottage.join(elfFeminin));
        assertTrue(maleCottage.getCharacters().isEmpty());
        assertNull(elfFeminin.getBuilding());
    }

    @Test
    @DisplayName("Les règles d'accès communes s'appliquent aussi au chalet")
    void testReglesCommunes() {
        assertFalse(maleCottage.join(new Imp("Fizzy", "M", 80)));
        assertTrue(maleCottage.getCharacters().isEmpty());
    }

    @Test
    @DisplayName("Sans restriction définie, seul le sexe est vérifié")
    void testSansRestriction() {
        Cottage cottage = new Cottage(120, 6, "M");
        assertFalse(cottage.join(elfFeminin));
        assertTrue(cottage.join(elfMasculin));
    }
}
