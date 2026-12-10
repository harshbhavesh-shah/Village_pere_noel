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
                Arguments.of("Esprit", new Spirit("Noël", "M", 500)),
                Arguments.of("Lycanthrope", new Werewolf("Garou", "M", 40)),
                Arguments.of("BonshommeDeNeige", new Snowman("Olaf", "M", 3))
        );
    }

    @Test
    @DisplayName("Renne, Esprit, Lycanthrope et Bonhomme de neige sont des créatures")
    void testHierarchie() {
        assertInstanceOf(Creature.class, new Reindeer("Rodolphe", "M", 5));
        assertInstanceOf(Creature.class, new Spirit("Noël", "M", 500));
        assertInstanceOf(Creature.class, new Werewolf("Garou", "M", 40));
        assertInstanceOf(Creature.class, new Snowman("Olaf", "M", 3));
    }

    @Test
    @DisplayName("Une créature n'est pas un humanoïde")
    void testPasHumanoide() {
        assertFalse(Humanoid.class.isInstance(new Reindeer("Rodolphe", "M", 5)));
    }

    @Test
    @DisplayName("Une farce baisse la magie d'une créature de 1")
    void testPercevoirFarce() {
        Reindeer reindeer = new Reindeer("Rodolphe", "M", 5);
        reindeer.perceivePrank();
        assertEquals(9, reindeer.getMagic());
    }

    @Test
    @DisplayName("Un renne n'est ni fantastique, ni travailleur, ni divertissable")
    void testRenneSansInterface() {
        Reindeer reindeer = new Reindeer("Rodolphe", "M", 5);
        assertFalse(isFantastic.class.isInstance(reindeer));
        assertFalse(Worker.class.isInstance(reindeer));
        assertFalse(Entertainable.class.isInstance(reindeer));
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("creaturesFantastiques")
    @DisplayName("etreFantastique augmente la magie de 2")
    void testEtreFantastique(String type, Creature creature) {
        assertInstanceOf(isFantastic.class, creature);
        ((isFantastic) creature).beFantastic();
        assertEquals(12, creature.getMagic());
    }

    @Test
    @DisplayName("Le lycanthrope est plus dangereux que les autres créatures")
    void testDangerosite() {
        assertEquals(1.5, new Werewolf("Garou", "M", 40).getDangerousness());
        assertEquals(1.0, new Reindeer("Rodolphe", "M", 5).getDangerousness());
        assertEquals(1.0, new Spirit("Noël", "M", 500).getDangerousness());
        assertEquals(1.0, new Snowman("Olaf", "M", 3).getDangerousness());
    }

    @Test
    @DisplayName("devorer retire la victime et traumatise les humanoïdes témoins")
    void testDevorer() {
        Werewolf garou = new Werewolf("Garou", "M", 40);
        Reindeer reindeer = new Reindeer("Rodolphe", "M", 5);
        Elf victim = new Elf("Bernard", "M", 350);
        Elf witness = new Elf("Buddy", "M", 30);
        Children children = new Children("Léa", "F", 8);
        School school = installer(new School(300, 40), garou, reindeer, victim, witness, children);

        garou.devour(victim, school);

        assertEquals(List.of(garou, reindeer, witness, children), school.getCharacters());
        assertNull(victim.getBuilding());
        assertEquals(10, victim.getMagic());
        // chaque humanoïde témoin perd 50 de magie
        assertEquals(10 - 50, witness.getMagic());
        assertEquals(10 - 50, children.getMagic());
        assertEquals(10, garou.getMagic());
        assertEquals(10, reindeer.getMagic());
    }
}
