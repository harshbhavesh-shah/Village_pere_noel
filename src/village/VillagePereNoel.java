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
    private static final int VARIATION_DE_FAIM_MIN = 1;
    private static final int VARIATION_DE_FAIM_MAX = 10;
    private static final int VARIATION_DE_FATIGUE_MIN = 1;
    private static final int VARIATION_DE_FATIGUE_MAX = 10;

    // Simulation de tour
    private static final int NB_TOURS = 20;
    private static final int ACTIONS_PAR_TOUR = 10;

    // Conditions de victoire
    private static final int QT_MAGIE_DEFAITE = 200;
    private static final int QT_MAGIE_VICTOIRE = 3000;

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
     *  Modifier aléatoirement l’état de certains personnages (les affamer, les fatiguer, etc.)
     *  et faire effectuer leurs activités propres (se divertir, travailler, se comporter en être fantastique).
     *  Chaque activité augmente la magie de Noël du personnage.
     */
    private void modifierEtatPersonnages() {
        for (Batiment b : batimentsActuels) {
            for (Personnage p : b.getPersonnages()) {
                if (!(b instanceof Confiserie) && random.nextDouble() < PROBABILITE_CHANGE_ETAT_PERSONNAGE) { // FAIM
                    p.augmenterFaim(random.nextInt(VARIATION_DE_FAIM_MAX - VARIATION_DE_FAIM_MIN) + VARIATION_DE_FAIM_MIN);
                }
                if (!(p.estEnRepos()) && random.nextDouble() < PROBABILITE_CHANGE_ETAT_PERSONNAGE) { // FATIGUE
                    p.augmenterFatigue(random.nextInt(VARIATION_DE_FATIGUE_MAX - VARIATION_DE_FATIGUE_MIN) + VARIATION_DE_FATIGUE_MIN);
                }
            }
            b.executerActivites();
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

    /**
     * Instancie une liste prédéfinie de personnages et les ajoute de manière aléatoire dans les bâtiments
     */
    public void ajouterPersonnages(){
        ArrayList<Personnage> personnages = new ArrayList<>();
        // Lutins
        personnages.add(new Lutin("Pixel", "M", 120));
        personnages.add(new Lutin("Grelot", "M", 85));
        personnages.add(new Lutin("Flocon", "F", 110));
        personnages.add(new Lutin("Praline", "F", 95));
        personnages.add(new Lutin("Zéphyr", "M", 130));
        // Elfes
        personnages.add(new Elfe("Elwen", "F", 200));
        personnages.add(new Elfe("Galadriel", "F", 350));
        personnages.add(new Elfe("Legolas", "M", 280));
        personnages.add(new Elfe("Thranduil", "M", 400));
        personnages.add(new Elfe("Arwen", "F", 250));
        // Fees
        personnages.add(new Fee("Aurora", "F", 90));
        personnages.add(new Fee("Clochette", "F", 50));
        personnages.add(new Fee("Flora", "F", 120));
        personnages.add(new Fee("Stella", "F", 80));
        personnages.add(new Fee("Azura", "F", 110));
        // Enfants
        personnages.add(new Enfant("Léo", "M", 8));
        personnages.add(new Enfant("Emma", "F", 7));
        personnages.add(new Enfant("Hugo", "M", 10));
        personnages.add(new Enfant("Chloé", "F", 9));
        personnages.add(new Enfant("Alice", "F", 6));
        // Rennes
        personnages.add(new Renne("Rudolph", "M", 6));
        personnages.add(new Renne("Tornado", "M", 4));
        personnages.add(new Renne("Comète", "F", 5));
        personnages.add(new Renne("Cupidon", "F", 3));
        personnages.add(new Renne("Éclair", "M", 7));
        // Lycanthropes
        personnages.add(new Lycanthrope("Fenrir", "M", 40));
        personnages.add(new Lycanthrope("Remus", "M", 35));
        personnages.add(new Lycanthrope("Lupa", "F", 38));
        personnages.add(new Lycanthrope("Sirius", "M", 42));
        personnages.add(new Lycanthrope("Silas", "M", 25));
        // Bonshommes de neige
        personnages.add(new BonshommeDeNeige("Olaf", "M", 2));
        personnages.add(new BonshommeDeNeige("Frosty", "M", 3));
        personnages.add(new BonshommeDeNeige("Crystal", "F", 1));
        personnages.add(new BonshommeDeNeige("Neigeux", "M", 2));
        personnages.add(new BonshommeDeNeige("Glacé", "M", 1));
        // Esprits
        personnages.add(new Esprit("Boreas", "M", 500));
        personnages.add(new Esprit("Gaia", "F", 1000));
        personnages.add(new Esprit("Ether", "M", 800));
        personnages.add(new Esprit("Notos", "M", 450));
        personnages.add(new Esprit("Euros", "M", 600));

        // Ajout des personnages aux bâtiments, de manière aléatoire
        for (Personnage p : personnages){
            int index = random.nextInt(this.batimentsActuels.size());
            while (!this.batimentsActuels.get(index).peutAccueillir(p)){ // tant que le personnage ne peut rejoindre la batiment, on change de batiment
                index = random.nextInt(this.batimentsActuels.size());
            }
            this.batimentsActuels.get(index).rejoindre(p);
        }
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
        Chalet chaletM = new Chalet(200,10,"M");
        Chalet chaletF = new Chalet(200,10,"F");
        Enclos enclosR = new Enclos(100,3, Renne.class);
        Enclos enclosE = new Enclos(100,3, Esprit.class);
        Enclos enclosB = new Enclos(100,3, BonshommeDeNeige.class);
        Enclos enclosL = new Enclos(100,3, Lycanthrope.class);
        Confiserie confiserie = new Confiserie(50,5);
        Atelier atelier = new Atelier(50,10);
        BureauDePoste poste = new BureauDePoste(30,3);
        Ecole ecole = new Ecole(1000,30);
        Boutique boutique = new Boutique(80,10);
        AireDeJeu aire = new AireDeJeu(150,20);
        Reserve reserve = new Reserve(100, 50);
        MaisonPN maisonPN = new MaisonPN(50);
        TourHorloge horloge = new TourHorloge(20);

        for (Batiment b : List.of(exterieur, chaletM, chaletF, enclosR, enclosL, enclosE, enclosB, confiserie, atelier, poste, ecole, boutique, aire, reserve, maisonPN, horloge)) {
            village.ajouterBatiment(b);
        }

        village.ajouterPersonnages();

        for(int tour = 1; tour < NB_TOURS; tour++) {
            System.out.println(Couleur.ANSI_YELLOW_BACKGROUND + "===>> Tour " + tour + "/" + NB_TOURS + " <<===" + Couleur.ANSI_RESET);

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
            if(magieTotale < QT_MAGIE_DEFAITE){
                System.out.println(Couleur.ANSI_RED + "Magie du village trop basse ! (" + magieTotale + "<" + QT_MAGIE_DEFAITE + ") - Vous avez Perdu !"); break;
            } else if(magieTotale > QT_MAGIE_VICTOIRE){
                System.out.println(Couleur.ANSI_CYAN + "Magie du village très élevée ! (" + magieTotale + ">" + QT_MAGIE_VICTOIRE + ") - Vous avez Gagné !"); break;
            }
        }
        System.out.println(Couleur.ANSI_RED + "Nombre de tours dépassé ! ("+ NB_TOURS + ") - Fin de partie !");
    }
}
