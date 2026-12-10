package personnages;

import batiments.Workshop;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static support.Peuplement.installer;

@DisplayName("Tests unitaires pour les humanoïdes")
class HumanoidTest {

    @Nested
    @DisplayName("Comportement commun des humanoïdes")
    class Commun {

        @Test
        @DisplayName("Elfe, Lutin, Fée et Enfant sont des humanoïdes")
        void testHierarchie() {
            assertInstanceOf(Humanoid.class, new Elf("Bernard", "M", 350));
            assertInstanceOf(Humanoid.class, new Imp("Fizzy", "M", 80));
            assertInstanceOf(Humanoid.class, new Fairy("Clochette", "F", 120));
            assertInstanceOf(Humanoid.class, new Children("Léa", "F", 8));
        }

        @Test
        @DisplayName("Un humanoïde n'est pas au travail par défaut")
        void testPasAuTravailParDefaut() {
            assertFalse(new Elf("Bernard", "M", 350).isWorking());
        }

        @Test
        @DisplayName("setTravail modifie l'état de travail")
        void testSetTravail() {
            Elf elf = new Elf("Bernard", "M", 350);
            elf.setWorking(true);
            assertTrue(elf.isWorking());
            elf.setWorking(false);
            assertFalse(elf.isWorking());
        }

        @Test
        @DisplayName("Une farce augmente la magie de 2 quand l'humanoïde ne travaille pas")
        void testFarceHorsTravail() {
            Elf elf = new Elf("Bernard", "M", 350);
            elf.perceivePrank();
            assertEquals(12, elf.getMagic());
        }

        @Test
        @DisplayName("Une farce ne change rien quand l'humanoïde travaille")
        void testFarceAuTravail() {
            Elf elf = new Elf("Bernard", "M", 350);
            elf.setWorking(true);
            elf.perceivePrank();
            assertEquals(10, elf.getMagic());
        }
    }

    @Nested
    @DisplayName("Travail et fatigue")
    class Travail {

        @Test
        @DisplayName("Travailler fatigue de 1 et met fin au repos")
        void testEffetsDuTravail() {
            Elf elf = new Elf("Bernard", "M", 350);
            elf.rest();
            elf.work();
            assertEquals(1, elf.getFatigue());
            assertFalse(elf.isResting());
        }

        @Test
        @DisplayName("À la fatigue maximale, on peut encore travailler")
        void testFatigueMaximale() {
            Elf elf = new Elf("Bernard", "M", 350);
            elf.increaseFatigue(Humanoid.MAX_FATIGUE);
            elf.work();
            assertTrue(elf.isWorking());
            assertEquals(Humanoid.MAX_FATIGUE + 1, elf.getFatigue());
        }

        @Test
        @DisplayName("Au-delà de la fatigue maximale, le travail est refusé")
        void testTropFatigue() {
            Elf elf = new Elf("Bernard", "M", 350);
            elf.setWorking(true);
            elf.increaseFatigue(Humanoid.MAX_FATIGUE + 1);
            elf.work();
            assertFalse(elf.isWorking());
            assertEquals(Humanoid.MAX_FATIGUE + 1, elf.getFatigue());
            assertEquals(10, elf.getMagic());
        }

        @Test
        @DisplayName("Se déplacer fait quitter le travail")
        void testSeDeplacer() {
            Elf elf = new Elf("Bernard", "M", 350);
            elf.work();
            elf.move();
            assertFalse(elf.isWorking());
        }
    }

    @Nested
    @DisplayName("Elfe")
    class ElfTest {

        @Test
        @DisplayName("Un elfe sait travailler mais ne se divertit pas et n'est pas fantastique")
        void testInterfaces() {
            Elf elf = new Elf("Bernard", "M", 350);
            assertInstanceOf(Worker.class, elf);
            assertFalse(Entertainable.class.isInstance(elf));
            assertFalse(IsFantastic.class.isInstance(elf));
        }

        @Test
        @DisplayName("travailler met l'elfe au travail et augmente sa magie de 2")
        void testTravailler() {
            Elf elf = new Elf("Bernard", "M", 350);
            elf.work();
            assertTrue(elf.isWorking());
            assertEquals(12, elf.getMagic());
        }
    }

    @Nested
    @DisplayName("Lutin")
    class ImpTest {

        @Test
        @DisplayName("Un lutin travaille, se divertit et est fantastique")
        void testInterfaces() {
            Imp imp = new Imp("Fizzy", "M", 80);
            assertInstanceOf(Worker.class, imp);
            assertInstanceOf(Entertainable.class, imp);
            assertInstanceOf(IsFantastic.class, imp);
        }

        @Test
        @DisplayName("travailler met le lutin au travail et augmente sa magie de 2")
        void testTravailler() {
            Imp imp = new Imp("Fizzy", "M", 80);
            imp.work();
            assertTrue(imp.isWorking());
            assertEquals(12, imp.getMagic());
        }

        @Test
        @DisplayName("seDivertir augmente la magie de 2")
        void testSeDivertir() {
            Imp imp = new Imp("Fizzy", "M", 80);
            imp.haveFun();
            assertEquals(12, imp.getMagic());
        }

        @Test
        @DisplayName("etreFantastique augmente la magie de 2")
        void testEtreFantastique() {
            Imp imp = new Imp("Fizzy", "M", 80);
            imp.beFantastic();
            assertEquals(12, imp.getMagic());
        }
    }

    @Nested
    @DisplayName("Farces du lutin")
    class ImpPranks {

        @Test
        @DisplayName("Sans bâtiment, aucune farce n'est faite")
        void testSansBatiment() {
            Imp imp = new Imp("Fizzy", "M", 80);
            assertNull(imp.playPrank());
            assertNull(imp.playPrank(Pranks.soupeBas));
        }

        @Test
        @DisplayName("Les autres occupants perçoivent la farce, pas son auteur")
        void testEffetsDeLaFarce() {
            Imp imp = new Imp("Fizzy", "M", 80);
            Elf libre = new Elf("Bernard", "M", 350);
            Elf occupe = new Elf("Buddy", "M", 30);
            Reindeer reindeer = new Reindeer("Rodolphe", "M", 5);
            occupe.setWorking(true);
            installer(new Workshop(400, 30), imp, libre, occupe, reindeer);

            assertEquals(Pranks.soupeBas, imp.playPrank(Pranks.soupeBas));

            assertEquals(10, imp.getMagic());
            assertEquals(12, libre.getMagic());
            assertEquals(10, occupe.getMagic());
            assertEquals(9, reindeer.getMagic());
        }

        @Test
        @DisplayName("Dans un bâtiment, une farce aléatoire finit par se produire")
        void testFarceAleatoire() {
            Imp imp = new Imp("Fizzy", "M", 80);
            installer(new Workshop(400, 30), imp);

            Pranks prank = null;
            for (int i = 0; i < 1000 && prank == null; i++) {
                prank = imp.playPrank();
            }

            assertNotNull(prank);
        }

        @Test
        @DisplayName("Se divertir ou être fantastique fait quitter le travail")
        void testQuitteLeTravail() {
            Imp imp = new Imp("Fizzy", "M", 80);
            imp.work();
            imp.haveFun();
            assertFalse(imp.isWorking());

            imp.work();
            imp.beFantastic();
            assertFalse(imp.isWorking());
        }
    }

    @Nested
    @DisplayName("Fée")
    class FairyTest {

        @Test
        @DisplayName("Une fée travaille et est fantastique mais ne se divertit pas")
        void testInterfaces() {
            Fairy fairy = new Fairy("Clochette", "F", 120);
            assertInstanceOf(Worker.class, fairy);
            assertInstanceOf(IsFantastic.class, fairy);
            assertFalse(Entertainable.class.isInstance(fairy));
        }

        @Test
        @DisplayName("travailler met la fée au travail et augmente sa magie de 2")
        void testTravailler() {
            Fairy fairy = new Fairy("Clochette", "F", 120);
            fairy.work();
            assertTrue(fairy.isWorking());
            assertEquals(12, fairy.getMagic());
        }

        @Test
        @DisplayName("etreFantastique augmente la magie de 2")
        void testEtreFantastique() {
            Fairy fairy = new Fairy("Clochette", "F", 120);
            fairy.beFantastic();
            assertEquals(12, fairy.getMagic());
        }
    }

    @Nested
    @DisplayName("Enfant")
    class ChildrenTest {

        @Test
        @DisplayName("Un enfant se divertit mais ne travaille pas")
        void testInterfaces() {
            Children children = new Children("Léa", "F", 8);
            assertInstanceOf(Entertainable.class, children);
            assertFalse(Worker.class.isInstance(children));
            assertFalse(IsFantastic.class.isInstance(children));
        }

        @Test
        @DisplayName("augmenterMagie double la valeur reçue")
        void testAugmenterMagieDouble() {
            Children children = new Children("Léa", "F", 8);
            children.increaseMagic(3);
            assertEquals(16, children.getMagic());
        }

        @Test
        @DisplayName("baisserMagie n'est pas doublée")
        void testBaisserMagieNonDoublee() {
            Children children = new Children("Léa", "F", 8);
            children.decreaseMagic(3);
            assertEquals(7, children.getMagic());
        }

        @Test
        @DisplayName("seDivertir augmente la magie de 4")
        void testSeDivertir() {
            Children children = new Children("Léa", "F", 8);
            children.haveFun();
            assertEquals(14, children.getMagic());
        }

        @Test
        @DisplayName("seDeplacer fait se divertir l'enfant")
        void testSeDeplacer() {
            Children children = new Children("Léa", "F", 8);
            children.move();
            assertEquals(14, children.getMagic());
        }

        @Test
        @DisplayName("Se divertir met fin au repos")
        void testFinDuRepos() {
            Children children = new Children("Léa", "F", 8);
            children.rest();
            children.haveFun();
            assertFalse(children.isResting());
        }

        @Test
        @DisplayName("Une farce augmente la magie de 4 car l'enfant double les gains")
        void testFarce() {
            Children children = new Children("Léa", "F", 8);
            children.perceivePrank();
            assertEquals(14, children.getMagic());
        }
    }
}
