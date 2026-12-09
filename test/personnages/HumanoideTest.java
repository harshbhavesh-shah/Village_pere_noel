package personnages;

import batiments.Atelier;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static support.Peuplement.installer;

@DisplayName("Tests unitaires pour les humanoïdes")
class HumanoideTest {

    @Nested
    @DisplayName("Comportement commun des humanoïdes")
    class Commun {

        @Test
        @DisplayName("Elfe, Lutin, Fée et Enfant sont des humanoïdes")
        void testHierarchie() {
            assertInstanceOf(Humanoide.class, new Elfe("Bernard", "M", 350));
            assertInstanceOf(Humanoide.class, new Lutin("Fizzy", "M", 80));
            assertInstanceOf(Humanoide.class, new Fee("Clochette", "F", 120));
            assertInstanceOf(Humanoide.class, new Enfant("Léa", "F", 8));
        }

        @Test
        @DisplayName("Un humanoïde n'est pas au travail par défaut")
        void testPasAuTravailParDefaut() {
            assertFalse(new Elfe("Bernard", "M", 350).estAuTravail());
        }

        @Test
        @DisplayName("setTravail modifie l'état de travail")
        void testSetTravail() {
            Elfe elfe = new Elfe("Bernard", "M", 350);
            elfe.setTravail(true);
            assertTrue(elfe.estAuTravail());
            elfe.setTravail(false);
            assertFalse(elfe.estAuTravail());
        }

        @Test
        @DisplayName("Une farce augmente la magie de 2 quand l'humanoïde ne travaille pas")
        void testFarceHorsTravail() {
            Elfe elfe = new Elfe("Bernard", "M", 350);
            elfe.percevoirFarce();
            assertEquals(12, elfe.getMagie());
        }

        @Test
        @DisplayName("Une farce ne change rien quand l'humanoïde travaille")
        void testFarceAuTravail() {
            Elfe elfe = new Elfe("Bernard", "M", 350);
            elfe.setTravail(true);
            elfe.percevoirFarce();
            assertEquals(10, elfe.getMagie());
        }
    }

    @Nested
    @DisplayName("Travail et fatigue")
    class Travail {

        @Test
        @DisplayName("Travailler fatigue de 1 et met fin au repos")
        void testEffetsDuTravail() {
            Elfe elfe = new Elfe("Bernard", "M", 350);
            elfe.seReposer();
            elfe.travailler();
            assertEquals(1, elfe.getFatigue());
            assertFalse(elfe.estEnRepos());
        }

        @Test
        @DisplayName("À la fatigue maximale, on peut encore travailler")
        void testFatigueMaximale() {
            Elfe elfe = new Elfe("Bernard", "M", 350);
            elfe.augmenterFatigue(Humanoide.FATIGUEMAX);
            elfe.travailler();
            assertTrue(elfe.estAuTravail());
            assertEquals(Humanoide.FATIGUEMAX + 1, elfe.getFatigue());
        }

        @Test
        @DisplayName("Au-delà de la fatigue maximale, le travail est refusé")
        void testTropFatigue() {
            Elfe elfe = new Elfe("Bernard", "M", 350);
            elfe.setTravail(true);
            elfe.augmenterFatigue(Humanoide.FATIGUEMAX + 1);
            elfe.travailler();
            assertFalse(elfe.estAuTravail());
            assertEquals(Humanoide.FATIGUEMAX + 1, elfe.getFatigue());
            assertEquals(10, elfe.getMagie());
        }

        @Test
        @DisplayName("Se déplacer fait quitter le travail")
        void testSeDeplacer() {
            Elfe elfe = new Elfe("Bernard", "M", 350);
            elfe.travailler();
            elfe.seDeplacer();
            assertFalse(elfe.estAuTravail());
        }
    }

    @Nested
    @DisplayName("Elfe")
    class ElfeTest {

        @Test
        @DisplayName("Un elfe sait travailler mais ne se divertit pas et n'est pas fantastique")
        void testInterfaces() {
            Elfe elfe = new Elfe("Bernard", "M", 350);
            assertInstanceOf(PeutTravailler.class, elfe);
            assertFalse(PeutSeDivertir.class.isInstance(elfe));
            assertFalse(EtreFantastique.class.isInstance(elfe));
        }

        @Test
        @DisplayName("travailler met l'elfe au travail et augmente sa magie de 2")
        void testTravailler() {
            Elfe elfe = new Elfe("Bernard", "M", 350);
            elfe.travailler();
            assertTrue(elfe.estAuTravail());
            assertEquals(12, elfe.getMagie());
        }
    }

    @Nested
    @DisplayName("Lutin")
    class LutinTest {

        @Test
        @DisplayName("Un lutin travaille, se divertit et est fantastique")
        void testInterfaces() {
            Lutin lutin = new Lutin("Fizzy", "M", 80);
            assertInstanceOf(PeutTravailler.class, lutin);
            assertInstanceOf(PeutSeDivertir.class, lutin);
            assertInstanceOf(EtreFantastique.class, lutin);
        }

        @Test
        @DisplayName("travailler met le lutin au travail et augmente sa magie de 2")
        void testTravailler() {
            Lutin lutin = new Lutin("Fizzy", "M", 80);
            lutin.travailler();
            assertTrue(lutin.estAuTravail());
            assertEquals(12, lutin.getMagie());
        }

        @Test
        @DisplayName("seDivertir augmente la magie de 2")
        void testSeDivertir() {
            Lutin lutin = new Lutin("Fizzy", "M", 80);
            lutin.seDivertir();
            assertEquals(12, lutin.getMagie());
        }

        @Test
        @DisplayName("etreFantastique augmente la magie de 2")
        void testEtreFantastique() {
            Lutin lutin = new Lutin("Fizzy", "M", 80);
            lutin.etreFantastique();
            assertEquals(12, lutin.getMagie());
        }
    }

    @Nested
    @DisplayName("Farces du lutin")
    class FarcesDuLutin {

        @Test
        @DisplayName("Sans bâtiment, aucune farce n'est faite")
        void testSansBatiment() {
            Lutin lutin = new Lutin("Fizzy", "M", 80);
            assertNull(lutin.faireFarce());
            assertNull(lutin.faireFarce(Farces.soupeBas));
        }

        @Test
        @DisplayName("Les autres occupants perçoivent la farce, pas son auteur")
        void testEffetsDeLaFarce() {
            Lutin lutin = new Lutin("Fizzy", "M", 80);
            Elfe libre = new Elfe("Bernard", "M", 350);
            Elfe occupe = new Elfe("Buddy", "M", 30);
            Renne renne = new Renne("Rodolphe", "M", 5);
            occupe.setTravail(true);
            installer(new Atelier(400, 30), lutin, libre, occupe, renne);

            assertEquals(Farces.soupeBas, lutin.faireFarce(Farces.soupeBas));

            assertEquals(10, lutin.getMagie());
            assertEquals(12, libre.getMagie());
            assertEquals(10, occupe.getMagie());
            assertEquals(9, renne.getMagie());
        }

        @Test
        @DisplayName("Dans un bâtiment, une farce aléatoire finit par se produire")
        void testFarceAleatoire() {
            Lutin lutin = new Lutin("Fizzy", "M", 80);
            installer(new Atelier(400, 30), lutin);

            Farces farce = null;
            for (int i = 0; i < 1000 && farce == null; i++) {
                farce = lutin.faireFarce();
            }

            assertNotNull(farce);
        }

        @Test
        @DisplayName("Se divertir ou être fantastique fait quitter le travail")
        void testQuitteLeTravail() {
            Lutin lutin = new Lutin("Fizzy", "M", 80);
            lutin.travailler();
            lutin.seDivertir();
            assertFalse(lutin.estAuTravail());

            lutin.travailler();
            lutin.etreFantastique();
            assertFalse(lutin.estAuTravail());
        }
    }

    @Nested
    @DisplayName("Fée")
    class FeeTest {

        @Test
        @DisplayName("Une fée travaille et est fantastique mais ne se divertit pas")
        void testInterfaces() {
            Fee fee = new Fee("Clochette", "F", 120);
            assertInstanceOf(PeutTravailler.class, fee);
            assertInstanceOf(EtreFantastique.class, fee);
            assertFalse(PeutSeDivertir.class.isInstance(fee));
        }

        @Test
        @DisplayName("travailler met la fée au travail et augmente sa magie de 2")
        void testTravailler() {
            Fee fee = new Fee("Clochette", "F", 120);
            fee.travailler();
            assertTrue(fee.estAuTravail());
            assertEquals(12, fee.getMagie());
        }

        @Test
        @DisplayName("etreFantastique augmente la magie de 2")
        void testEtreFantastique() {
            Fee fee = new Fee("Clochette", "F", 120);
            fee.etreFantastique();
            assertEquals(12, fee.getMagie());
        }
    }

    @Nested
    @DisplayName("Enfant")
    class EnfantTest {

        @Test
        @DisplayName("Un enfant se divertit mais ne travaille pas")
        void testInterfaces() {
            Enfant enfant = new Enfant("Léa", "F", 8);
            assertInstanceOf(PeutSeDivertir.class, enfant);
            assertFalse(PeutTravailler.class.isInstance(enfant));
            assertFalse(EtreFantastique.class.isInstance(enfant));
        }

        @Test
        @DisplayName("augmenterMagie double la valeur reçue")
        void testAugmenterMagieDouble() {
            Enfant enfant = new Enfant("Léa", "F", 8);
            enfant.augmenterMagie(3);
            assertEquals(16, enfant.getMagie());
        }

        @Test
        @DisplayName("baisserMagie n'est pas doublée")
        void testBaisserMagieNonDoublee() {
            Enfant enfant = new Enfant("Léa", "F", 8);
            enfant.baisserMagie(3);
            assertEquals(7, enfant.getMagie());
        }

        @Test
        @DisplayName("seDivertir augmente la magie de 4")
        void testSeDivertir() {
            Enfant enfant = new Enfant("Léa", "F", 8);
            enfant.seDivertir();
            assertEquals(14, enfant.getMagie());
        }

        @Test
        @DisplayName("seDeplacer fait se divertir l'enfant")
        void testSeDeplacer() {
            Enfant enfant = new Enfant("Léa", "F", 8);
            enfant.seDeplacer();
            assertEquals(14, enfant.getMagie());
        }

        @Test
        @DisplayName("Se divertir met fin au repos")
        void testFinDuRepos() {
            Enfant enfant = new Enfant("Léa", "F", 8);
            enfant.seReposer();
            enfant.seDivertir();
            assertFalse(enfant.estEnRepos());
        }

        @Test
        @DisplayName("Une farce augmente la magie de 4 car l'enfant double les gains")
        void testFarce() {
            Enfant enfant = new Enfant("Léa", "F", 8);
            enfant.percevoirFarce();
            assertEquals(14, enfant.getMagie());
        }
    }
}
