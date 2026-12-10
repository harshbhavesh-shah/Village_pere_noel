package personnages;

import batiments.School;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;
import static support.Peuplement.installer;

@DisplayName("Tests unitaires pour les créatures")
class CreatureTest {

    static Stream<Arguments> creaturesFantastiques() {
        return Stream.of(
                Arguments.of("Esprit", new Esprit("Noël", "M", 500)),
                Arguments.of("Lycanthrope", new Lycanthrope("Garou", "M", 40)),
                Arguments.of("BonshommeDeNeige", new BonshommeDeNeige("Olaf", "M", 3))
        );
    }

    @Test
    @DisplayName("Renne, Esprit, Lycanthrope et Bonhomme de neige sont des créatures")
    void testHierarchie() {
        assertInstanceOf(Creature.class, new Renne("Rodolphe", "M", 5));
        assertInstanceOf(Creature.class, new Esprit("Noël", "M", 500));
        assertInstanceOf(Creature.class, new Lycanthrope("Garou", "M", 40));
        assertInstanceOf(Creature.class, new BonshommeDeNeige("Olaf", "M", 3));
    }

    @Test
    @DisplayName("Une créature n'est pas un humanoïde")
    void testPasHumanoide() {
        assertFalse(Humanoide.class.isInstance(new Renne("Rodolphe", "M", 5)));
    }

    @Test
    @DisplayName("Une farce baisse la magie d'une créature de 1")
    void testPercevoirFarce() {
        Renne renne = new Renne("Rodolphe", "M", 5);
        renne.perceivePrank();
        assertEquals(9, renne.getMagic());
    }

    @Test
    @DisplayName("Un renne n'est ni fantastique, ni travailleur, ni divertissable")
    void testRenneSansInterface() {
        Renne renne = new Renne("Rodolphe", "M", 5);
        assertFalse(EtreFantastique.class.isInstance(renne));
        assertFalse(PeutTravailler.class.isInstance(renne));
        assertFalse(PeutSeDivertir.class.isInstance(renne));
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("creaturesFantastiques")
    @DisplayName("etreFantastique augmente la magie de 2")
    void testEtreFantastique(String type, Creature creature) {
        assertInstanceOf(EtreFantastique.class, creature);
        ((EtreFantastique) creature).beFantastic();
        assertEquals(12, creature.getMagic());
    }

    @Test
    @DisplayName("Le lycanthrope est plus dangereux que les autres créatures")
    void testDangerosite() {
        assertEquals(1.5, new Lycanthrope("Garou", "M", 40).getDangerousness());
        assertEquals(1.0, new Renne("Rodolphe", "M", 5).getDangerousness());
        assertEquals(1.0, new Esprit("Noël", "M", 500).getDangerousness());
        assertEquals(1.0, new BonshommeDeNeige("Olaf", "M", 3).getDangerousness());
    }

    @Test
    @DisplayName("devorer retire la victime et traumatise les humanoïdes témoins")
    void testDevorer() {
        Lycanthrope garou = new Lycanthrope("Garou", "M", 40);
        Renne renne = new Renne("Rodolphe", "M", 5);
        Elfe victim = new Elfe("Bernard", "M", 350);
        Elfe witness = new Elfe("Buddy", "M", 30);
        Enfant enfant = new Enfant("Léa", "F", 8);
        School school = installer(new School(300, 40), garou, renne, victim, witness, enfant);

        garou.devour(victim, school);

        assertEquals(List.of(garou, renne, witness, enfant), school.getCharacters());
        assertNull(victim.getBuilding());
        assertEquals(10, victim.getMagic());
        // chaque humanoïde témoin perd 50 de magie
        assertEquals(10 - 50, witness.getMagic());
        assertEquals(10 - 50, enfant.getMagic());
        assertEquals(10, garou.getMagic());
        assertEquals(10, renne.getMagic());
    }
}
