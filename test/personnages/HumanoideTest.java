package personnages;

import batiments.Workshop;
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
            assertFalse(new Elfe("Bernard", "M", 350).isWorking());
        }

        @Test
        @DisplayName("setTravail modifie l'état de travail")
        void testSetTravail() {
            Elfe elfe = new Elfe("Bernard", "M", 350);
            elfe.setWorking(true);
            assertTrue(elfe.isWorking());
            elfe.setWorking(false);
            assertFalse(elfe.isWorking());
        }

        @Test
        @DisplayName("Une farce augmente la magie de 2 quand l'humanoïde ne travaille pas")
        void testFarceHorsTravail() {
            Elfe elfe = new Elfe("Bernard", "M", 350);
            elfe.perceivePrank();
            assertEquals(12, elfe.getMagic());
        }

        @Test
        @DisplayName("Une farce ne change rien quand l'humanoïde travaille")
        void testFarceAuTravail() {
            Elfe elfe = new Elfe("Bernard", "M", 350);
            elfe.setWorking(true);
            elfe.perceivePrank();
            assertEquals(10, elfe.getMagic());
        }
    }

    @Nested
    @DisplayName("Travail et fatigue")
    class Travail {

        @Test
        @DisplayName("Travailler fatigue de 1 et met fin au repos")
        void testEffetsDuTravail() {
            Elfe elfe = new Elfe("Bernard", "M", 350);
            elfe.rest();
            elfe.work();
            assertEquals(1, elfe.getFatigue());
            assertFalse(elfe.isResting());
        }

        @Test
        @DisplayName("À la fatigue maximale, on peut encore travailler")
        void testFatigueMaximale() {
            Elfe elfe = new Elfe("Bernard", "M", 350);
            elfe.increaseFatigue(Humanoide.MAX_FATIGUE);
            elfe.work();
            assertTrue(elfe.isWorking());
            assertEquals(Humanoide.MAX_FATIGUE + 1, elfe.getFatigue());
        }

        @Test
        @DisplayName("Au-delà de la fatigue maximale, le travail est refusé")
        void testTropFatigue() {
            Elfe elfe = new Elfe("Bernard", "M", 350);
            elfe.setWorking(true);
            elfe.increaseFatigue(Humanoide.MAX_FATIGUE + 1);
            elfe.work();
            assertFalse(elfe.isWorking());
            assertEquals(Humanoide.MAX_FATIGUE + 1, elfe.getFatigue());
            assertEquals(10, elfe.getMagic());
        }

        @Test
        @DisplayName("Se déplacer fait quitter le travail")
        void testSeDeplacer() {
            Elfe elfe = new Elfe("Bernard", "M", 350);
            elfe.work();
            elfe.move();
            assertFalse(elfe.isWorking());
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
            elfe.work();
            assertTrue(elfe.isWorking());
            assertEquals(12, elfe.getMagic());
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
            lutin.work();
            assertTrue(lutin.isWorking());
            assertEquals(12, lutin.getMagic());
        }

        @Test
        @DisplayName("seDivertir augmente la magie de 2")
        void testSeDivertir() {
            Lutin lutin = new Lutin("Fizzy", "M", 80);
            lutin.haveFun();
            assertEquals(12, lutin.getMagic());
        }

        @Test
        @DisplayName("etreFantastique augmente la magie de 2")
        void testEtreFantastique() {
            Lutin lutin = new Lutin("Fizzy", "M", 80);
            lutin.beFantastic();
            assertEquals(12, lutin.getMagic());
        }
    }

    @Nested
    @DisplayName("Farces du lutin")
    class FarcesDuLutin {

        @Test
        @DisplayName("Sans bâtiment, aucune farce n'est faite")
        void testSansBatiment() {
            Lutin lutin = new Lutin("Fizzy", "M", 80);
            assertNull(lutin.playPrank());
            assertNull(lutin.playPrank(Farces.soupeBas));
        }

        @Test
        @DisplayName("Les autres occupants perçoivent la farce, pas son auteur")
        void testEffetsDeLaFarce() {
            Lutin lutin = new Lutin("Fizzy", "M", 80);
            Elfe libre = new Elfe("Bernard", "M", 350);
            Elfe occupe = new Elfe("Buddy", "M", 30);
            Renne renne = new Renne("Rodolphe", "M", 5);
            occupe.setWorking(true);
            installer(new Workshop(400, 30), lutin, libre, occupe, renne);

            assertEquals(Farces.soupeBas, lutin.playPrank(Farces.soupeBas));

            assertEquals(10, lutin.getMagic());
            assertEquals(12, libre.getMagic());
            assertEquals(10, occupe.getMagic());
            assertEquals(9, renne.getMagic());
        }

        @Test
        @DisplayName("Dans un bâtiment, une farce aléatoire finit par se produire")
        void testFarceAleatoire() {
            Lutin lutin = new Lutin("Fizzy", "M", 80);
            installer(new Workshop(400, 30), lutin);

            Farces prank = null;
            for (int i = 0; i < 1000 && prank == null; i++) {
                prank = lutin.playPrank();
            }

            assertNotNull(prank);
        }

        @Test
        @DisplayName("Se divertir ou être fantastique fait quitter le travail")
        void testQuitteLeTravail() {
            Lutin lutin = new Lutin("Fizzy", "M", 80);
            lutin.work();
            lutin.haveFun();
            assertFalse(lutin.isWorking());

            lutin.work();
            lutin.beFantastic();
            assertFalse(lutin.isWorking());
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
            fee.work();
            assertTrue(fee.isWorking());
            assertEquals(12, fee.getMagic());
        }

        @Test
        @DisplayName("etreFantastique augmente la magie de 2")
        void testEtreFantastique() {
            Fee fee = new Fee("Clochette", "F", 120);
            fee.beFantastic();
            assertEquals(12, fee.getMagic());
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
            enfant.increaseMagic(3);
            assertEquals(16, enfant.getMagic());
        }

        @Test
        @DisplayName("baisserMagie n'est pas doublée")
        void testBaisserMagieNonDoublee() {
            Enfant enfant = new Enfant("Léa", "F", 8);
            enfant.decreaseMagic(3);
            assertEquals(7, enfant.getMagic());
        }

        @Test
        @DisplayName("seDivertir augmente la magie de 4")
        void testSeDivertir() {
            Enfant enfant = new Enfant("Léa", "F", 8);
            enfant.haveFun();
            assertEquals(14, enfant.getMagic());
        }

        @Test
        @DisplayName("seDeplacer fait se divertir l'enfant")
        void testSeDeplacer() {
            Enfant enfant = new Enfant("Léa", "F", 8);
            enfant.move();
            assertEquals(14, enfant.getMagic());
        }

        @Test
        @DisplayName("Se divertir met fin au repos")
        void testFinDuRepos() {
            Enfant enfant = new Enfant("Léa", "F", 8);
            enfant.rest();
            enfant.haveFun();
            assertFalse(enfant.isResting());
        }

        @Test
        @DisplayName("Une farce augmente la magie de 4 car l'enfant double les gains")
        void testFarce() {
            Enfant enfant = new Enfant("Léa", "F", 8);
            enfant.perceivePrank();
            assertEquals(14, enfant.getMagic());
        }
    }
}
