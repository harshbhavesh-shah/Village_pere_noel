package village;

import _systeme.Couleur;
import batiments.*;
import nourritures.Nourritures;
import personnages.*;

import java.util.List;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class VillagePereNoel {

    private final PereNoel pereNoel;
    private final double superficieMax;
    private final int capaciteAccueilMax ;
    private final List<Batiment> batimentsActuels;

    // Probabilités des événements aléatoires (par tour)
    private static final double PROBABILITE_CHANGE_ETAT_PERSONNAGE = 0.2;
    private static final double PROBABILITE_SALIR_BATIMENT = 0.1;
    private static final double PROBABILITE_AUGMENTER_RESERVE = 0.3;
    private static final double PROBABILITE_EMMETRE_SON = 0.3;

    // Rencontres funèbres
    private static final double PROBABILITE_RENCONTRE_FUNEBRE = 0.1;
    private static final double CHANCE_DEVORER_EN_REPOS = 0.7;
    private static final double CHANCE_DEVORER_BRUYANT = 0.2;

    // Variations d'état
    private static final int VARIATION_DE_FAIM = 2;
    private static final int VARIATION_DE_FATIGUE = 3;

    // Simulation de tour
    private static final int NB_TOURS = 20;
    private static final int ACTIONS_PAR_TOUR = 3;

    private static final Random random = new Random();

    /**
     * Construit un village sans bâtiment.
     *
     * @param superficieMax la superficie maximale du village
     * @param capaciteMax la capacité d'accueil maximale
     */
    public VillagePereNoel(double superficieMax, int capaciteMax) {
        this.pereNoel = PereNoel.getInstance();
        this.superficieMax = superficieMax;
        this.capaciteAccueilMax = capaciteMax;
        this.batimentsActuels = new ArrayList<>();
    }

    public void ajouterBatiment(Batiment b) {
        batimentsActuels.add(b);
    }

    /**
     *  Calcule le nombre de totaux de personnages présents au village du Père Noël.
     *
     * @return le nombre total de personnages
     */
    public int calculerNombrePersonnages() {
        int totalPersonnages = 0;
        for (Batiment b : batimentsActuels) {
            totalPersonnages += b.getPersonnages().size();
        }
        return totalPersonnages;
    }

    /**
     *  Le village permet d’afficher le nombre de personnages présents au village du Père Noël.
     */
    public void afficherNombrePersonnages() {
        System.out.println("Personnages au village : " + calculerNombrePersonnages());
    }

    /**
     *  Le village permet d’afficher les personnages de tous les bâtiments.
     */
    public void afficherPersonnagesDansBatiments() {
        for (Batiment b : batimentsActuels) {
            System.out.println(b + " :");
            for (Personnage p : b.getPersonnages()) {
                System.out.println("  - " + p);
            }
        }
    }

    /**
     *  Modifier aléatoirement l’état de certains personnages (les affamer, les fatiguer, etc.) ;
     */
    private void modifierEtatPersonnages() {
        for (Batiment b : batimentsActuels) {
            for (Personnage p : b.getPersonnages()) {
                if (random.nextDouble() < PROBABILITE_CHANGE_ETAT_PERSONNAGE) {
                    p.augmenterFaim(VARIATION_DE_FAIM);
                    p.augmenterFatigue(VARIATION_DE_FATIGUE);
                }
            }
        }
    }

    /**
     * Modifier aléatoirement l’état de propreté de certains bâtiments ;
     */
    private void modifierProprete() {
        for (Batiment b : batimentsActuels) {
            if (random.nextDouble() < PROBABILITE_SALIR_BATIMENT && !(b instanceof Exterieur)) {
                b.augmenterSalete();
            }
        }
    }

    /**
     *  Augmenter aléatoirement les quantités de certaines nourritures dans certaines réserves ;
     */
    private void augmenterNourriture() {
        for (Batiment b : batimentsActuels) {
            if (b instanceof Reserve reserve) {
                for (Nourritures nourriture : Nourritures.values()) {
                    if (random.nextDouble() < PROBABILITE_AUGMENTER_RESERVE) {
                        reserve.augmenterReserve(nourriture, 1 + random.nextInt(3));
                    }
                }
            }
        }
    }

    /**
     * Générer aléatoirement l’émission de sons de certains personnages ;
     */
    private void emettreSonsPersonnages() {
        for (Batiment b : batimentsActuels) {
            for (Personnage p : b.getPersonnages()) {
                if (random.nextDouble() < PROBABILITE_EMMETRE_SON) {
                    p.emettreSon();
                }
            }
        }
    }

    /**
     *  Générer aléatoirement des rencontres funèbres.
     *  – Lors de rencontres funèbres, les humanoïdes se fassent dévorer par les
     *  créatures, surtout quand ils se reposent ou, dans une moindre mesure, quand ils sont bruyants.
     *  Quand cela arrive, cela a pour effet de baisser drastiquement la magie de Noël des humanoïdes
     *  assistant à la scène.
     */
    private void rencontresFunebres() {
        for (Batiment batiment : batimentsActuels) {
            //nous créons des listes temporaires de créatures et d'humainoides présents
            // dans un bâtiment donné à un "moment" (tour) donné.
            List<Creature> listCreatures = new ArrayList<>();
            List<Humanoide> listHumanoides = new ArrayList<>();
            for (Personnage p : batiment.getPersonnages()) {
                if (p instanceof Creature creature) listCreatures.add(creature);
                else if (p instanceof Humanoide humanoide) listHumanoides.add(humanoide);
            }
            if (listCreatures.isEmpty() || listHumanoides.isEmpty()) continue;
            if (random.nextDouble() >= PROBABILITE_RENCONTRE_FUNEBRE) continue;

            Creature predateur = listCreatures.get(random.nextInt(listCreatures.size()));
            Humanoide victime = listHumanoides.get(random.nextInt(listHumanoides.size()));

            double chance = 0;
            if (victime.estEnRepos()) chance = CHANCE_DEVORER_EN_REPOS;      // plus frequent : "surtout quand ils se reposent".
            else if (victime.estBruyant()) chance = CHANCE_DEVORER_BRUYANT;  // "dans une moindre mesure, quand ils sont bruyants"
            chance = Math.min(1.0, chance * predateur.getDangerosite());

            if (random.nextDouble() < chance) {
                System.out.println(Couleur.ANSI_RED_BACKGROUND + predateur + " dévore " + victime + " dans " + batiment + " !" + Couleur.ANSI_RESET);
                predateur.devorer(victime, batiment);
            }
        }
    }

    /**
     * Pour l'instant ne fait que reset de valeur du "bruyant" à false.
     * Mais extensible à d'autres attributs si besoin.
     */
    private void reinitialiserEtatsTemporaires() {
        for (Batiment b : batimentsActuels) {
            for (Personnage p : b.getPersonnages()) {
                p.resetBruyant();
            }
        }
    }

    //TODO : Méthodes secondaires associées au menu d'IHM.
    // A modifier selon IHM, règles et comportement attendus du jeu.
    // Ajouter boucles où neccesaires pour ressayer et gestion des exceptions, etc.
    private final Scanner scanner = new Scanner(System.in);

    /**
     * Lit un entier au clavier, en redemandant tant que la saisie est invalide.
     *
     * @return l'entier saisi
     */
    private int lireEntier() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print(Couleur.ANSI_BLUE + "Entrez un nombre : ");
                System.out.print(Couleur.ANSI_RESET);
            }
        }
    }

    /**
     * Demande à l'utilisateur de choisir un bâtiment.
     *
     * @return le bâtiment choisi, ou {@code null} si le choix est invalide
     */
    private Batiment choisirBatiment() {
        for (int i = 0; i < batimentsActuels.size(); i++) {
            System.out.println(i + ") " + batimentsActuels.get(i));
        }
        System.out.print("Numéro du bâtiment : ");
        int choix = lireEntier();
        if (choix < 0 || choix >= batimentsActuels.size()) {
            System.out.println("Choix invalide");
            return null;
        }
        return batimentsActuels.get(choix);
    }

    /**
     * Cherche le bâtiment où se trouve un personnage.
     *
     * @param p le personnage recherché
     * @return le bâtiment, ou {@code null} si le personnage est introuvable
     */
    private Batiment trouverBatimentDePersonnage(Personnage p) {
        for (Batiment b : batimentsActuels) {
            if (b.getPersonnages().contains(p)) return b;
        }
        return null;
    }

    /**
     * Demande à l'utilisateur de choisir un personnage.
     *
     * @return le personnage choisi, ou {@code null} si le choix est invalide
     */
    private Personnage choisirPersonnage(Batiment b) {
        for (int i = 0; i < b.getPersonnages().size(); i++) {
            System.out.println(i + ") " + b.getPersonnages().get(i));
        }
        System.out.print("Numéro du personnage : ");
        int choix = lireEntier();
        if (choix < 0 || choix >= b.getPersonnages().size()) {
            System.out.println(Couleur.ANSI_RED + "Choix invalide" + Couleur.ANSI_RESET);
            return null;
        }
        return b.getPersonnages().get(choix);
    }
    // Méthodes associées au menu/IHM

    /**
     *  Passer la main au Père Noël (et donc à l’utilisateur) pour qu'il s'occupe du village du Père
     *  Noël (son nombre d’actions par intervalle est limité).
     *
     * @param actionsMax le nombre maximal d'actions du tour
     */
    private void tourPereNoel(int actionsMax) {
//      Scanner scanner = new Scanner(System.in);
        for (int i = 0; i < actionsMax; i++) {
            System.out.println("\n" + Couleur.ANSI_GREEN_BACKGROUND + " > " + Couleur.ANSI_RESET
                    + Couleur.ANSI_GREEN + " Action " + (i + 1) + "/" + actionsMax + " : 1) Examiner  2) Demander entretien  3) Transferer  4) Interagir avec l'horloge  0) Finir le tour" + Couleur.ANSI_RESET);
            int choix = scanner.nextInt();
            if (choix == 0) break;
            switch (choix) {

                case 1 -> {
                    Batiment b = choisirBatiment();
                    if (b != null) System.out.println(pereNoel.examinerBatiment(b));
                }
                case 2 -> {
                    Batiment b = choisirBatiment();
                    if (b != null) System.out.println(pereNoel.demanderEntretien(b));
                }
                case 3 -> {
                    System.out.println("Bâtiment source :");
                    Batiment source = choisirBatiment();
                    if (source == null) break;
                    Personnage p = choisirPersonnage(source);
                    if (p == null) break;
                    System.out.println("Bâtiment de destination :");
                    Batiment destination = choisirBatiment();
                    if (destination != null) pereNoel.transfererPersonnage(p, source, destination);
                }
                case 4 -> {
                    for(Batiment b : batimentsActuels){
                        if(b instanceof TourHorloge tour){
                            tour.analyser(batimentsActuels);
                        }
                    }
                }
                default -> System.out.println(Couleur.ANSI_RED + "Choix invalide" + Couleur.ANSI_RESET);

            }
        }
    }

    /**
     * Lance la simulation du village, tour par tour.
     *
     * @param args les arguments de la ligne de commande (non utilisés)
     * @throws InterruptedException si la pause entre deux tours est interrompue
     */
    public static void main(String[] args) throws InterruptedException {
        VillagePereNoel village = new VillagePereNoel(3000, 100);

        Exterieur exterieur = new Exterieur(3000,100);
        Chalet chalet = new Chalet(200,10,"M");
        Enclos enclos = new Enclos(100,5, Renne.class);
        Confiserie confiserie = new Confiserie(50,5);
        Atelier atelier = new Atelier(50,10);
        BureauDePoste poste = new BureauDePoste(30,3);
        Ecole ecole = new Ecole(1000,30);
        Boutique boutique = new Boutique(80,10);
        AireDeJeu aire = new AireDeJeu(150,20);
        Reserve reserve = new Reserve(100, 50);
        MaisonPN maisonPN = new MaisonPN(50);
        TourHorloge horloge = new TourHorloge(20);

        for (Batiment b : List.of(exterieur, chalet, enclos, confiserie, atelier, poste, ecole, boutique, aire, reserve, maisonPN, horloge)) {
            village.ajouterBatiment(b);
        }

        // --- Personnages (nom, sexe, age) ---
        atelier.rejoindre(new Lutin("Pixel", "M", 120));
        poste.rejoindre(new Elfe("Elwen", "F", 200));
        atelier.rejoindre(new Fee("Aurora", "F", 90));
        aire.rejoindre(new Enfant("Léo", "M", 8));

        enclos.rejoindre(new Renne("Rudolph", "M", 6));
        ecole.rejoindre(new Lycanthrope("Fenrir", "M", 40));
        aire.rejoindre(new BonshommeDeNeige("Olaf", "M", 2));
        ecole.rejoindre(new Esprit("Boreas", "M", 500));

        for (int tour = 1; tour <= NB_TOURS; tour++) {
            System.out.println(Couleur.ANSI_YELLOW_BACKGROUND + "===>> Tour " + tour + " <<===" + Couleur.ANSI_RESET);

            village.afficherNombrePersonnages();
            village.reinitialiserEtatsTemporaires();
            village.modifierEtatPersonnages();
            village.modifierProprete();
            village.augmenterNourriture();
            village.emettreSonsPersonnages();
            village.rencontresFunebres();

            village.tourPereNoel(ACTIONS_PAR_TOUR);

            Thread.sleep(1000); //arrêt d'une seconde entre iterations

            // Check victoire / défaite
            int magieTotale = horloge.compterMagie(village.batimentsActuels);
            if(magieTotale < 30){
                System.out.println(Couleur.ANSI_RED + "Magie du village trop basse ! (" + magieTotale + "<30) - Vous avez Perdu !"); break;
            } else if(magieTotale > 300){
                System.out.println(Couleur.ANSI_CYAN + "Magie du village très élevée ! (" + magieTotale + ">300) - Vous avez Gagné !"); break;
            }
        }
    }
}
