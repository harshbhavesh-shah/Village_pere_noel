package personnages;

import nourritures.Nourritures;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests unitaires pour le bonhomme de neige")
class BonshommeDeNeigeTest {

    private BonshommeDeNeige olaf;

    @BeforeEach
    void setUp() {
        olaf = new BonshommeDeNeige("Olaf", "M", 3);
    }

    @Test
    @DisplayName("Il commence avec 5 points de vie et n'est pas fondu")
    void testEtatInitial() {
        assertEquals(5, olaf.getVie());
        assertFalse(olaf.estFondu());
    }

    @Test
    @DisplayName("fondre retire des points de vie sans toucher à la magie")
    void testFondre() {
        olaf.fondre(2);
        assertEquals(3, olaf.getVie());
        assertEquals(10, olaf.getMagie());
    }

    @Test
    @DisplayName("Une fois fondu, la vie reste à 0 et la magie tombe à 0")
    void testFonduCompletement() {
        olaf.fondre(8);
        assertEquals(0, olaf.getVie());
        assertTrue(olaf.estFondu());
        assertEquals(0, olaf.getMagie());

        olaf.fondre(1);
        assertEquals(0, olaf.getVie());
    }

    @Test
    @DisplayName("Un bonhomme de neige fondu ne peut plus être fantastique")
    void testFonduSansMagie() {
        olaf.fondre(5);
        olaf.etreFantastique();
        assertEquals(0, olaf.getMagie());
    }

    @Test
    @DisplayName("Manger diminue la faim et le fait fondre")
    void testSeRestaurer() {
        olaf.augmenterFaim(5);
        olaf.seRestaurer(Nourritures.BISCUITS);
        assertEquals(2, olaf.getFaim());
        assertEquals(4, olaf.getVie());
    }

    @Test
    @DisplayName("Manger sans avoir faim le fait aussi fondre")
    void testSeRestaurerSansFaim() {
        olaf.seRestaurer(Nourritures.BISCUITS);
        assertEquals(0, olaf.getFaim());
        assertEquals(4, olaf.getVie());
    }
}
