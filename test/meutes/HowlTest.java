package meutes;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;
import static support.Console.capturer;

@DisplayName("Tests unitaires pour les hurlements et les niveaux des lycanthropes")
class HowlTest {

    private static Werewolf wolf(String name, int force) {
        return new Werewolf(name, Gender.MALE, AgeCategory.ADULTE, force, 1);
    }
    private final Random random = new Random(42);
    private static int howlCount(String output) {
        return output.split("a fait un hurlement", -1).length - 1;
    }
    private Pack aPack() {
        return Pack.createPack(List.of(
                new Werewolf("Alpha", Gender.MALE, AgeCategory.ADULTE, 8, 4),
                new Werewolf("Luna", Gender.FEMALE, AgeCategory.JEUNE, 3, 6)));
    }

    @Test
    @DisplayName("Chaque catégorie d'âge donne son bonus de niveau")
    void testLevelBonuses() {
        assertEquals(0, AgeCategory.JEUNE.getLevelBonus());
        assertEquals(10, AgeCategory.ADULTE.getLevelBonus());
        assertEquals(5, AgeCategory.VIEUX.getLevelBonus());
    }

    @Test
    @DisplayName("Le niveau additionne force, domination, âge et rang")
    void testLevel() {
        Werewolf werewolf = wolf("Fenrir", 8);
        assertEquals(18, werewolf.getLevel());
        werewolf.increaseDominance();
        assertEquals(19, werewolf.getLevel());
        werewolf.setRank(Rank.ALPHA);
        assertEquals(42, werewolf.getLevel());
        werewolf.setRank(Rank.OMEGA);
        assertEquals(19, werewolf.getLevel());
    }

    @Test
    @DisplayName("La domination monte et descend d'un point")
    void testDominance() {
        Werewolf werewolf = wolf("Fenrir", 8);
        werewolf.increaseDominance();
        werewolf.increaseDominance();
        werewolf.decreaseDominance();
        assertEquals(1, werewolf.getDominanceFactor());
    }

    @Test
    @DisplayName("Deux lycanthropes peuvent échanger leur rang")
    void testExchangeRank() {
        Werewolf first = wolf("A", 5);
        Werewolf second = wolf("B", 5);
        first.setRank(Rank.ALPHA);
        second.setRank(Rank.BETA);
        first.exchangeRank(second);
        assertEquals(Rank.BETA, first.getRank());
        assertEquals(Rank.ALPHA, second.getRank());
    }

    @Disabled
    @Test
    @DisplayName("Quitter la meute fait perdre son rang")
    void testLeavingPackResetsRank() {
        Werewolf werewolf = wolf("Fenrir", 8);
        werewolf.setPack(aPack());
        werewolf.setRank(Rank.GAMMA);
        capturer(werewolf::leavePack);
        assertTrue(werewolf.isLoner());
        assertNull(werewolf.getRank());
    }

    @Test
    @DisplayName("Un hurlement conserve ses attributs et s'affiche")
    void testHowl() {
        Werewolf first = wolf("A", 5);
        Werewolf second = wolf("B", 5);
        Howl howl = new Howl(HowlType.DOMINATION, first, second, true);
        assertEquals(HowlType.DOMINATION, howl.getType());
        assertSame(first, howl.getHowler());
        assertSame(second, howl.getTarget());
        assertTrue(howl.isResponse());
        assertTrue(capturer(howl::display).contains("A : a fait un hurlement de type : DOMINATION"));
    }

    @Test
    @DisplayName("Un lycanthrope humain ne hurle pas")
    void testHumanDoesNotHowl() {
        Werewolf first = wolf("A", 20);
        Werewolf second = wolf("B", 5);
        first.transform(random);
        String output = capturer(() -> first.howl(HowlType.DOMINATION, second, List.of(first, second), false));
        assertEquals(0, howlCount(output));
        assertEquals(0, first.getDominanceFactor());
        assertEquals(0, second.getDominanceFactor());
    }

    @Test
    @DisplayName("Un lycanthrope humain n'entend pas les hurlements")
    void testHumanDoesNotHearHowl() {
        Werewolf first = wolf("A", 20);
        Werewolf second = wolf("B", 5);
        second.transform(random);
        String output = capturer(() -> first.howl(HowlType.DOMINATION, second, List.of(first, second), false));
        assertEquals(1, howlCount(output));
        assertEquals(0, first.getDominanceFactor());
        assertEquals(0, second.getDominanceFactor());
    }

    @Test
    @DisplayName("Face à un plus fort, la cible se soumet")
    void testSuccessfulDomination() {
        Werewolf strong = wolf("Fort", 20);
        Werewolf weak = wolf("Faible", 5);
        String output = capturer(() -> strong.howl(
                HowlType.DOMINATION, weak, List.of(strong, weak), false));
        assertTrue(output.contains("Faible : a fait un hurlement de type : SOUMISSION"));
        assertEquals(1, strong.getDominanceFactor());
        assertEquals(-1, weak.getDominanceFactor());
    }

    @Test
    @DisplayName("Face à un plus faible, la cible répond avec agressivité")
    void testFailedDomination() {
        Werewolf weak = wolf("Faible", 1);
        Werewolf strong = wolf("Fort", 20);
        String output = capturer(() -> weak.howl(
                HowlType.DOMINATION, strong, List.of(weak, strong), false));
        assertTrue(output.contains("Fort : a fait un hurlement de type : AGRESSIVITE"));
        assertEquals(-1, weak.getDominanceFactor());
        assertEquals(1, strong.getDominanceFactor());
    }

    @Test
    @DisplayName("Un oméga se soumet même s'il est plus fort")
    void testOmegaSubmits() {
        Werewolf weak = wolf("Faible", 1);
        Werewolf omega = wolf("Omega", 50);
        omega.setRank(Rank.OMEGA);
        String output = capturer(() -> weak.howl(
                HowlType.DOMINATION, omega, List.of(weak, omega), false));
        assertTrue(output.contains("Omega : a fait un hurlement de type : SOUMISSION"));
        assertEquals(1, weak.getDominanceFactor());
    }

    @Disabled
    @Test
    @DisplayName("Dans une même meute, la soumission échange les rangs")
    void testSubmissionExchangesRanks() {
        Pack pack = aPack();
        Werewolf strong = wolf("Fort", 40);
        Werewolf leader = wolf("Chef", 1);
        strong.setPack(pack);
        leader.setPack(pack);
        strong.setRank(Rank.GAMMA);
        leader.setRank(Rank.BETA);
        capturer(() -> strong.howl(
                HowlType.DOMINATION, leader, List.of(strong, leader), false));
        assertEquals(Rank.BETA, strong.getRank());
        assertEquals(Rank.GAMMA, leader.getRank());
    }

    @Test
    @DisplayName("Les témoins ignorent un hurlement qui ne les vise pas")
    void testUninvolvedWerewolfIgnoresHowl() {
        Werewolf strong = wolf("Fort", 20);
        Werewolf weak = wolf("Faible", 5);
        Werewolf witness = wolf("Temoin", 5);
        capturer(() -> strong.howl(
                HowlType.DOMINATION, weak, List.of(strong, weak, witness), false));
        assertEquals(0, witness.getDominanceFactor());
    }

    @Disabled
    @Test
    @DisplayName("Un appel reçoit la réponse de la meute, pas celle des solitaires")
    void testCallAnsweredByPack() {
        Pack pack = aPack();
        Werewolf first = wolf("A", 5);
        Werewolf second = wolf("B", 5);
        Werewolf loner = wolf("Solitaire", 5);
        first.setPack(pack);
        second.setPack(pack);
        String output = capturer(() -> first.howl(
                HowlType.APPEL, null, List.of(first, second, loner), false));
        assertEquals(2, howlCount(output));
        assertTrue(output.contains("B : a fait un hurlement de type : APPEL"));
        assertFalse(output.contains("Solitaire : a fait"));
    }

    @Disabled
    @Test
    @DisplayName("Personne ne répond à une réponse")
    void testResponseDoesNotPropagate() {
        Pack pack = aPack();
        Werewolf first = wolf("A", 5);
        Werewolf second = wolf("B", 5);
        first.setPack(pack);
        second.setPack(pack);
        String output = capturer(() -> first.howl(
                HowlType.APPEL, null, List.of(first, second), true));
        assertEquals(1, howlCount(output));
    }

    @Disabled
    @Test
    @DisplayName("Un membre d'une autre meute répond parfois à un appel")
    void testOtherPackMayAnswer() {
        Werewolf first = wolf("A", 5);
        Werewolf otherPackMember = wolf("Autre", 5);
        first.setPack(aPack());
        otherPackMember.setPack(aPack());
        int responses = 0;
        int attempts = 300;
        for (int i = 0; i < attempts; i++) {
            String output = capturer(() -> first.howl(
                    HowlType.APPEL, null, List.of(first, otherPackMember), false));
            responses += howlCount(output) - 1;
        }
        assertTrue(responses > 0, "l'autre meute devrait répondre de temps en temps");
        assertTrue(responses < attempts, "l'autre meute ne devrait pas toujours répondre");
    }
}
