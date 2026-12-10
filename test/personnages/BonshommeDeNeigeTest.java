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
        assertEquals(5, olaf.getLife());
        assertFalse(olaf.isMelted());
    }

    @Test
    @DisplayName("fondre retire des points de vie sans toucher à la magie")
    void testFondre() {
        olaf.melt(2);
        assertEquals(3, olaf.getLife());
        assertEquals(10, olaf.getMagic());
    }

    @Test
    @DisplayName("Une fois fondu, la vie reste à 0 et la magie tombe à 0")
    void testFonduCompletement() {
        olaf.melt(8);
        assertEquals(0, olaf.getLife());
        assertTrue(olaf.isMelted());
        assertEquals(0, olaf.getMagic());

        olaf.melt(1);
        assertEquals(0, olaf.getLife());
    }

    @Test
    @DisplayName("Un bonhomme de neige fondu ne peut plus être fantastique")
    void testFonduSansMagie() {
        olaf.melt(5);
        olaf.beFantastic();
        assertEquals(0, olaf.getMagic());
    }

    @Test
    @DisplayName("Manger diminue la faim et le fait fondre")
    void testSeRestaurer() {
        olaf.increaseHunger(5);
        olaf.eat(Nourritures.BISCUITS);
        assertEquals(2, olaf.getHunger());
        assertEquals(4, olaf.getLife());
    }

    @Test
    @DisplayName("Manger sans avoir faim le fait aussi fondre")
    void testSeRestaurerSansFaim() {
        olaf.eat(Nourritures.BISCUITS);
        assertEquals(0, olaf.getHunger());
        assertEquals(4, olaf.getLife());
    }
}
