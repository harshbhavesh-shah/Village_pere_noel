package integration;

import batiments.*;
import nourriture.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import personnages.*;

import java.lang.reflect.Field;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests d'intégration du Village du Père Noël")
class VillagePereNoelIntegrationTest {

    @Test
    @DisplayName("Scénario Atelier: Travail des elfes et lutins avec pause goûter")
    void scenarioAtelierTravailEtNourriture() throws Exception {
        Atelier atelier = new Atelier(400, 30);

        atelier.setCategorieAutorise(CategoriePersonnage.humanoide);
        atelier.setTypesAutorise(new TypePersonnage[]{TypePersonnage.Elfe, TypePersonnage.Lutin});

        Elfe chefAtelier = new Elfe("Bernard", "M", 350);
        Lutin artisan1 = new Lutin("Fizzy", "M", 80);
        Lutin artisan2 = new Lutin("Jingle", "F", 75);
        Renne renne = new Renne("Comète", "F", 4);

        atelier.rejoindre(chefAtelier);
        atelier.rejoindre(artisan1);
        atelier.rejoindre(artisan2);
        atelier.rejoindre(renne);

        assertEquals(3, atelier.getPersonnages().size());
        assertTrue(atelier.getPersonnages().contains(chefAtelier));
        assertTrue(atelier.getPersonnages().contains(artisan1));
        assertTrue(atelier.getPersonnages().contains(artisan2));
        assertFalse(atelier.getPersonnages().contains(renne));

        chefAtelier.augmenterMagie(100);
        chefAtelier.baisserMagie(40);

        Biscuit biscuit = new Biscuit();
        ChocolatChaud chocolat = new ChocolatChaud();
        int apportGouter = biscuit.getValeurNutritive() + chocolat.getValeurNutritive();
        assertEquals(9, apportGouter, "Un biscuit (4) et un chocolat chaud (5) apportent 9 unités");

        chefAtelier.augmenterMagie(apportGouter);

        Field magieField = Personnage.class.getDeclaredField("magie");
        magieField.setAccessible(true);
        assertEquals(69, magieField.get(chefAtelier));
    }

    @Test
    @DisplayName("Scénario Enclos: Hébergement des rennes, alimentation et entretien")
    void scenarioEnclosRennes() throws Exception {
        Enclos enclosRennes = new Enclos(800, 10, TypePersonnage.Renne);

        enclosRennes.setCategorieAutorise(CategoriePersonnage.creature);
        enclosRennes.setTypesAutorise(new TypePersonnage[]{TypePersonnage.Renne});

        Renne rodolphe = new Renne("Rodolphe", "M", 6);
        Renne tornade = new Renne("Tornade", "F", 5);
        Enfant visiteur = new Enfant("Timmy", "M", 9);

        enclosRennes.rejoindre(rodolphe);
        enclosRennes.rejoindre(tornade);
        enclosRennes.rejoindre(visiteur);

        assertEquals(2, enclosRennes.getPersonnages().size());
        assertTrue(enclosRennes.getPersonnages().contains(rodolphe));
        assertTrue(enclosRennes.getPersonnages().contains(tornade));
        assertFalse(enclosRennes.getPersonnages().contains(visiteur));

        Gruau gruau = new Gruau();
        assertEquals(10, gruau.getValeurNutritive());

        assertEquals(Proprete.bon, enclosRennes.getDegreProprete());
        enclosRennes.setDegreProprete(Proprete.mauvais);
        assertEquals(Proprete.mauvais, enclosRennes.getDegreProprete());

        enclosRennes.setDegreProprete(Proprete.bon);
        assertEquals(Proprete.bon, enclosRennes.getDegreProprete());
    }

    @Test
    @DisplayName("Scénario Confiserie: Visite des enfants et dégustation de friandises")
    void scenarioConfiserieEnfants() throws Exception {
        Confiserie confiserie = new Confiserie(120, 15);

        confiserie.setCategorieAutorise(CategoriePersonnage.humanoide);
        confiserie.setTypesAutorise(new TypePersonnage[]{TypePersonnage.Enfant, TypePersonnage.Fee});

        Enfant lea = new Enfant("Léa", "F", 10);
        Fee feeClochette = new Fee("Clochette", "F", 150);
        BonhommeDeNeige olaf = new BonhommeDeNeige("Olaf", "M", 2);

        confiserie.rejoindre(lea);
        confiserie.rejoindre(feeClochette);
        confiserie.rejoindre(olaf);

        assertEquals(2, confiserie.getPersonnages().size());
        assertTrue(confiserie.getPersonnages().contains(lea));
        assertTrue(confiserie.getPersonnages().contains(feeClochette));
        assertFalse(confiserie.getPersonnages().contains(olaf));

        List<Nourriture> panier = List.of(new Bonbon(), new Guimauve(), new SucreOrge());
        int totalApport = panier.stream().mapToInt(Nourriture::getValeurNutritive).sum();
        assertEquals(1 + 2 + 2, totalApport, "Total pour bonbon (1) + guimauve (2) + sucre d'orge (2) = 5");
    }

    @Test
    @DisplayName("Scénario Bâtiments spéciaux: Maison du Père Noël et Tour de l'Horloge")
    void scenarioBatimentsSpeciaux() {
        MaisonPN maisonPN = new MaisonPN(500);
        TourHorloge tourHorloge = new TourHorloge(150);

        assertEquals(0, maisonPN.getCapacite(), "La maison du PN a une capacité initiale de 0");
        assertEquals(0, tourHorloge.getCapacite(), "La tour de l'horloge a une capacité initiale de 0");
        assertEquals(Proprete.bon, maisonPN.getDegreProprete());
        assertEquals(Proprete.bon, tourHorloge.getDegreProprete());
    }

    @Test
    @DisplayName("Recensement de tous les types de personnages dans le village")
    void scenarioRecensementVillage() {
        List<Personnage> villageois = List.of(
                new BonhommeDeNeige("Olaf", "M", 3),
                new Elfe("Legolas", "M", 100),
                new Enfant("Zoé", "F", 7),
                new Esprit("Sylphe", "Autre", 200),
                new Fee("Aura", "F", 80),
                new Lutin("Grelot", "M", 40),
                new Lycanthrope("Grispoil", "M", 50),
                new Renne("Éclair", "M", 4)
        );

        long humanoides = villageois.stream()
                .filter(p -> p.getCategorie() == CategoriePersonnage.humanoide)
                .count();

        long creatures = villageois.stream()
                .filter(p -> p.getCategorie() == CategoriePersonnage.creature)
                .count();

        assertEquals(4, humanoides, "Il doit y avoir 4 humanoides (Elfe, Enfant, Fee, Lutin)");
        assertEquals(4, creatures, "Il doit y avoir 4 creatures (BonhommeDeNeige, Esprit, Lycanthrope, Renne)");
        assertEquals(8, villageois.size());
    }
}
