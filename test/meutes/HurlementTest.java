package meutes;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static support.Console.capturer;

@DisplayName("Tests unitaires pour les hurlements et les niveaux des lycanthropes")
class HurlementTest {

    private static Lycanthrope loup(String nom, int force) {
        return new Lycanthrope(nom, Sexe.MALE, CategorieAge.ADULTE, force, 1);
    }

    private static int nombreDeHurlements(String sortie) {
        return sortie.split("a fait un hurlement", -1).length - 1;
    }

    @Test
    @DisplayName("Chaque catégorie d'âge donne son bonus de niveau")
    void testBonusNiveau() {
        assertEquals(0, CategorieAge.JEUNE.getBonusNiveau());
        assertEquals(10, CategorieAge.ADULTE.getBonusNiveau());
        assertEquals(5, CategorieAge.VIEUX.getBonusNiveau());
    }

    @Test
    @DisplayName("Le niveau additionne force, domination, âge et rang")
    void testNiveau() {
        Lycanthrope l = loup("Fenrir", 8);
        assertEquals(8 + 10, l.getNiveau());

        l.augmenterDomination();
        assertEquals(8 + 1 + 10, l.getNiveau());

        l.setRang(Rang.ALPHA);
        assertEquals(8 + 1 + 10 + 23, l.getNiveau());

        l.setRang(Rang.OMEGA);
        assertEquals(8 + 1 + 10, l.getNiveau());
    }

    @Test
    @DisplayName("La domination monte et descend d'un point")
    void testDomination() {
        Lycanthrope l = loup("Fenrir", 8);
        l.augmenterDomination();
        l.augmenterDomination();
        l.baisserDomination();
        assertEquals(1, l.getDominanceFactor());
    }

    @Test
    @DisplayName("Deux lycanthropes peuvent échanger leur rang")
    void testEchangerRang() {
        Lycanthrope a = loup("A", 5);
        Lycanthrope b = loup("B", 5);
        a.setRang(Rang.ALPHA);
        b.setRang(Rang.BETA);

        a.echangerRang(b);

        assertEquals(Rang.BETA, a.getRank());
        assertEquals(Rang.ALPHA, b.getRank());
    }

    @Test
    @DisplayName("Quitter la meute fait perdre son rang")
    void testQuitterMeutePerdRang() {
        Lycanthrope l = loup("Fenrir", 8);
        l.setPack(new Meute());
        l.setRang(Rang.GAMMA);

        capturer(l::leavePack);

        assertTrue(l.isLoner());
        assertNull(l.getRank());
    }

    @Test
    @DisplayName("Un hurlement garde son type, son hurleur, sa cible et s'il est une réponse")
    void testHurlement() {
        Lycanthrope a = loup("A", 5);
        Lycanthrope b = loup("B", 5);
        Hurlement h = new Hurlement(TypeHurlement.DOMINATION, a, b, true);

        assertEquals(TypeHurlement.DOMINATION, h.getType());
        assertSame(a, h.getHurleur());
        assertSame(b, h.getCible());
        assertTrue(h.getReponce());
        assertTrue(capturer(h::caracHurlement).contains("A : a fait un hurlement de type : DOMINATION"));
    }

    @Test
    @DisplayName("Un lycanthrope sous forme humaine ne hurle pas")
    void testHumainNeHurlePas() {
        Lycanthrope a = loup("A", 20);
        Lycanthrope b = loup("B", 5);
        a.transform();

        String sortie = capturer(() -> a.howl(TypeHurlement.DOMINATION, b, List.of(a, b), false));

        assertEquals(0, nombreDeHurlements(sortie));
        assertEquals(0, a.getDominanceFactor());
        assertEquals(0, b.getDominanceFactor());
    }

    @Test
    @DisplayName("Un lycanthrope sous forme humaine n'entend pas les hurlements")
    void testHumainNEntendPas() {
        Lycanthrope a = loup("A", 20);
        Lycanthrope b = loup("B", 5);
        b.transform();

        String sortie = capturer(() -> a.howl(TypeHurlement.DOMINATION, b, List.of(a, b), false));

        assertEquals(1, nombreDeHurlements(sortie));
        assertEquals(0, a.getDominanceFactor());
        assertEquals(0, b.getDominanceFactor());
    }

    @Test
    @DisplayName("Face à un plus fort, la cible se soumet et le dominant gagne en domination")
    void testDominationReussie() {
        Lycanthrope fort = loup("Fort", 20);
        Lycanthrope faible = loup("Faible", 5);

        String sortie = capturer(() -> fort.howl(TypeHurlement.DOMINATION, faible, List.of(fort, faible), false));

        assertTrue(sortie.contains("Faible : a fait un hurlement de type : SOUMISSION"));
        assertEquals(1, fort.getDominanceFactor());
        assertEquals(-1, faible.getDominanceFactor());
    }

    @Test
    @DisplayName("Face à un plus faible, la cible répond avec agressivité")
    void testDominationRatee() {
        Lycanthrope faible = loup("Faible", 1);
        Lycanthrope fort = loup("Fort", 20);

        String sortie = capturer(() -> faible.howl(TypeHurlement.DOMINATION, fort, List.of(faible, fort), false));

        assertTrue(sortie.contains("Fort : a fait un hurlement de type : AGRESSIVITE"));
        assertEquals(-1, faible.getDominanceFactor());
        assertEquals(1, fort.getDominanceFactor());
    }

    @Test
    @DisplayName("Un oméga se soumet même s'il est plus fort")
    void testOmegaSeSoumet() {
        Lycanthrope faible = loup("Faible", 1);
        Lycanthrope omega = loup("Omega", 50);
        omega.setRang(Rang.OMEGA);

        String sortie = capturer(() -> faible.howl(TypeHurlement.DOMINATION, omega, List.of(faible, omega), false));

        assertTrue(sortie.contains("Omega : a fait un hurlement de type : SOUMISSION"));
        assertEquals(1, faible.getDominanceFactor());
    }

    @Test
    @DisplayName("Dans une même meute, la soumission échange les rangs")
    void testSoumissionEchangeRangs() {
        Meute meute = new Meute();
        Lycanthrope fort = loup("Fort", 40);
        Lycanthrope chef = loup("Chef", 1);
        fort.setPack(meute);
        chef.setPack(meute);
        fort.setRang(Rang.GAMMA);
        chef.setRang(Rang.BETA);

        capturer(() -> fort.howl(TypeHurlement.DOMINATION, chef, List.of(fort, chef), false));

        assertEquals(Rang.BETA, fort.getRank());
        assertEquals(Rang.GAMMA, chef.getRank());
    }

    @Test
    @DisplayName("Les autres lycanthropes ignorent un hurlement qui ne les vise pas")
    void testTemoinNonVise() {
        Lycanthrope fort = loup("Fort", 20);
        Lycanthrope faible = loup("Faible", 5);
        Lycanthrope temoin = loup("Temoin", 5);

        capturer(() -> fort.howl(TypeHurlement.DOMINATION, faible, List.of(fort, faible, temoin), false));

        assertEquals(0, temoin.getDominanceFactor());
    }

    @Test
    @DisplayName("Un appel reçoit la réponse de la meute, pas celle des solitaires")
    void testAppelMemeMeute() {
        Meute meute = new Meute();
        Lycanthrope a = loup("A", 5);
        Lycanthrope b = loup("B", 5);
        Lycanthrope solitaire = loup("Solitaire", 5);
        a.setPack(meute);
        b.setPack(meute);

        String sortie = capturer(() -> a.howl(TypeHurlement.APPEL, null, List.of(a, b, solitaire), false));

        assertEquals(2, nombreDeHurlements(sortie));
        assertTrue(sortie.contains("B : a fait un hurlement de type : APPEL"));
        assertFalse(sortie.contains("Solitaire : a fait"));
    }

    @Test
    @DisplayName("Personne ne répond à une réponse")
    void testPasDeReponseAUneReponse() {
        Meute meute = new Meute();
        Lycanthrope a = loup("A", 5);
        Lycanthrope b = loup("B", 5);
        a.setPack(meute);
        b.setPack(meute);

        String sortie = capturer(() -> a.howl(TypeHurlement.APPEL, null, List.of(a, b), true));

        assertEquals(1, nombreDeHurlements(sortie));
    }

    @Test
    @DisplayName("Un membre d'une autre meute répond parfois à un appel")
    void testAppelAutreMeute() {
        Lycanthrope a = loup("A", 5);
        Lycanthrope autre = loup("Autre", 5);
        a.setPack(new Meute());
        autre.setPack(new Meute());

        int reponses = 0;
        int essais = 300;
        for (int i = 0; i < essais; i++) {
            String sortie = capturer(() -> a.howl(TypeHurlement.APPEL, null, List.of(a, autre), false));
            reponses += nombreDeHurlements(sortie) - 1;
        }

        assertTrue(reponses > 0, "l'autre meute devrait répondre de temps en temps");
        assertTrue(reponses < essais, "l'autre meute ne devrait pas toujours répondre");
    }
}
