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

    private final PereNoel santa;
    private final double maxArea;
    private final int maxCapacity ;
    private final List<Batiment> currentBuildings;

    // Probabilités des événements aléatoires (par tour)
    private static final double STATE_CHANGE_PROBABILITY = 0.2;
    private static final double DIRTY_BUILDING_PROBABILITY = 0.1;
    private static final double RESTOCK_PROBABILITY = 0.3;
    private static final double NOISE_PROBABILITY = 0.3;

    // Rencontres funèbres
    private static final double DEADLY_ENCOUNTER_PROBABILITY = 0.1;
    private static final double DEVOUR_CHANCE_RESTING = 0.7;
    private static final double DEVOUR_CHANCE_NOISY = 0.2;

    // Variations d'état
    private static final int MIN_HUNGER_CHANGE = 1;
    private static final int MAX_HUNGER_CHANGE = 10;
    private static final int MIN_FATIGUE_CHANGE = 1;
    private static final int MAX_FATIGUE_CHANGE = 10;

    // Simulation de tour
    private static final int TURN_COUNT = 20;
    private static final int ACTIONS_PER_TURN = 10;

    // Conditions de victoire
    private static final int DEFEAT_MAGIC_THRESHOLD = 200;
    private static final int VICTORY_MAGIC_THRESHOLD = 3000;

    private static final Random random = new Random();

    /**
     * Construit un village sans bâtiment.
     *
     * @param maxArea la superficie maximale du village
     * @param maxCapacity la capacité d'accueil maximale
     */
    public VillagePereNoel(double maxArea, int maxCapacity) {
        this.santa = PereNoel.getInstance();
        this.maxArea = maxArea;
        this.maxCapacity = maxCapacity;
        this.currentBuildings = new ArrayList<>();
    }

    public void addBuilding(Batiment b) {
        currentBuildings.add(b);
    }

    /**
     *  Calcule le nombre de totaux de personnages présents au village du Père Noël.
     *
     * @return le nombre total de personnages
     */
    public int countCharacters() {
        int characterCount = 0;
        for (Batiment b : currentBuildings) {
            characterCount += b.getCharacters().size();
        }
        return characterCount;
    }

    /**
     *  Le village permet d’afficher le nombre de personnages présents au village du Père Noël.
     */
    public void displayCharacterCount() {
        System.out.println("Personnages au village : " + countCharacters());
    }

    /**
     *  Le village permet d’afficher les personnages de tous les bâtiments.
     */
    public void displayCharactersByBuilding() {
        for (Batiment b : currentBuildings) {
            System.out.println(b + " :");
            for (Personnage p : b.getCharacters()) {
                System.out.println("  - " + p);
            }
        }
    }

    /**
     *  Modifier aléatoirement l’état de certains characters (les affamer, les fatiguer, etc.)
     *  et faire effectuer leurs activités propres (se divertir, travailler, se comporter en être fantastique).
     *  Chaque activité augmente la magie de Noël du personnage.
     */
    private void changeCharacterStates() {
        for (Batiment b : currentBuildings) {
            for (Personnage p : b.getCharacters()) {
                if (!(b instanceof Confiserie) && random.nextDouble() < STATE_CHANGE_PROBABILITY) { // FAIM
                    p.increaseHunger(random.nextInt(MAX_HUNGER_CHANGE - MIN_HUNGER_CHANGE) + MIN_HUNGER_CHANGE);
                }
                if (!(p.isResting()) && random.nextDouble() < STATE_CHANGE_PROBABILITY) { // FATIGUE
                    p.increaseFatigue(random.nextInt(MAX_FATIGUE_CHANGE - MIN_FATIGUE_CHANGE) + MIN_FATIGUE_CHANGE);
                }
            }
            b.runActivities();
        }
    }

    /**
     * Modifier aléatoirement l’état de propreté de certains bâtiments ;
     */
    private void changeCleanliness() {
        for (Batiment b : currentBuildings) {
            if (random.nextDouble() < DIRTY_BUILDING_PROBABILITY && !(b instanceof Exterieur)) {
                b.makeDirtier();
            }
        }
    }

    /**
     *  Augmenter aléatoirement les quantités de certaines nourritures dans certaines réserves ;
     */
    private void restockFood() {
        for (Batiment b : currentBuildings) {
            if (b instanceof Reserve storehouse) {
                for (Nourritures food : Nourritures.values()) {
                    if (random.nextDouble() < RESTOCK_PROBABILITY) {
                        storehouse.increaseStock(food, 1 + random.nextInt(3));
                    }
                }
            }
        }
    }

    /**
     * Générer aléatoirement l’émission de sons de certains personnages ;
     */
    private void makeCharactersNoisy() {
        for (Batiment b : currentBuildings) {
            for (Personnage p : b.getCharacters()) {
                if (random.nextDouble() < NOISE_PROBABILITY) {
                    p.makeNoise();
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
    private void deadlyEncounters() {
        for (Batiment building : currentBuildings) {
            //nous créons des listes temporaires de créatures et d'humainoides présents
            // dans un bâtiment donné à un "moment" (tour) donné.
            List<Creature> creatures = new ArrayList<>();
            List<Humanoide> humanoids = new ArrayList<>();
            for (Personnage p : building.getCharacters()) {
                if (p instanceof Creature creature) creatures.add(creature);
                else if (p instanceof Humanoide humanoid) humanoids.add(humanoid);
            }
            if (creatures.isEmpty() || humanoids.isEmpty()) continue;
            if (random.nextDouble() >= DEADLY_ENCOUNTER_PROBABILITY) continue;

            Creature predator = creatures.get(random.nextInt(creatures.size()));
            Humanoide victim = humanoids.get(random.nextInt(humanoids.size()));

            double chance = 0;
            if (victim.isResting()) chance = DEVOUR_CHANCE_RESTING;      // plus frequent : "surtout quand ils se reposent".
            else if (victim.isNoisy()) chance = DEVOUR_CHANCE_NOISY;  // "dans une moindre mesure, quand ils sont bruyants"
            chance = Math.min(1.0, chance * predator.getDangerousness());

            if (random.nextDouble() < chance) {
                System.out.println(Couleur.ANSI_RED_BACKGROUND + predator + " dévore " + victim + " dans " + building + " !" + Couleur.ANSI_RESET);
                predator.devour(victim, building);
            }
        }
    }

    /**
     * Pour l'instant ne fait que reset de valeur du "bruyant" à false.
     * Mais extensible à d'autres attributs si besoin.
     */
    private void resetTemporaryStates() {
        for (Batiment b : currentBuildings) {
            for (Personnage p : b.getCharacters()) {
                p.resetNoisy();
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
    private int readInteger() {
        while (true) {
            String input = scanner.nextLine().trim();
            if (input.matches("-?\\d+")){
                return Integer.parseInt(input);
            }
            else if(!input.isEmpty()){
                System.out.println(Couleur.ANSI_RED + "Entrée invalide, veuillez recommencer" + Couleur.ANSI_RESET);
            }
        }
    }

    /**
     * Demande à l'utilisateur de choisir un bâtiment.
     *
     * @return le bâtiment choisi, ou {@code null} si le choix est invalide
     */
    private Batiment chooseBuilding() {
        for (int i = 0; i < currentBuildings.size(); i++) {
            System.out.println(i + ") " + currentBuildings.get(i));
        }
        System.out.print("Numéro du bâtiment : ");
        int choice = readInteger();
        if (choice < 0 || choice >= currentBuildings.size()) {
            System.out.println("Choix invalide");
            return null;
        }
        return currentBuildings.get(choice);
    }

    /**
     * Cherche le bâtiment où se trouve un personnage.
     *
     * @param p le personnage recherché
     * @return le bâtiment, ou {@code null} si le personnage est introuvable
     */
    private Batiment findCharacterBuilding(Personnage p) {
        for (Batiment b : currentBuildings) {
            if (b.getCharacters().contains(p)) return b;
        }
        return null;
    }

    /**
     * Demande à l'utilisateur de choisir un personnage.
     *
     * @return le personnage choisi, ou {@code null} si le choix est invalide
     */
    private Personnage chooseCharacter(Batiment b) {
        for (int i = 0; i < b.getCharacters().size(); i++) {
            System.out.println(i + ") " + b.getCharacters().get(i));
        }
        System.out.print("Numéro du personnage : ");
        int choice = readInteger();
        if (choice < 0 || choice >= b.getCharacters().size()) {
            System.out.println(Couleur.ANSI_RED + "Choix invalide" + Couleur.ANSI_RESET);
            return null;
        }
        return b.getCharacters().get(choice);
    }

    /**
     * Instancie une liste prédéfinie de personnages et les ajoute de manière aléatoire dans les bâtiments
     */
    public void addCharacters(){
        ArrayList<Personnage> characters = new ArrayList<>();
        // Lutins
        characters.add(new Lutin("Pixel", "M", 120));
        characters.add(new Lutin("Grelot", "M", 85));
        characters.add(new Lutin("Flocon", "F", 110));
        characters.add(new Lutin("Praline", "F", 95));
        characters.add(new Lutin("Zéphyr", "M", 130));
        // Elfes
        characters.add(new Elfe("Elwen", "F", 200));
        characters.add(new Elfe("Galadriel", "F", 350));
        characters.add(new Elfe("Legolas", "M", 280));
        characters.add(new Elfe("Thranduil", "M", 400));
        characters.add(new Elfe("Arwen", "F", 250));
        // Fees
        characters.add(new Fee("Aurora", "F", 90));
        characters.add(new Fee("Clochette", "F", 50));
        characters.add(new Fee("Flora", "F", 120));
        characters.add(new Fee("Stella", "F", 80));
        characters.add(new Fee("Azura", "F", 110));
        // Enfants
        characters.add(new Enfant("Léo", "M", 8));
        characters.add(new Enfant("Emma", "F", 7));
        characters.add(new Enfant("Hugo", "M", 10));
        characters.add(new Enfant("Chloé", "F", 9));
        characters.add(new Enfant("Alice", "F", 6));
        // Rennes
        characters.add(new Renne("Rudolph", "M", 6));
        characters.add(new Renne("Tornado", "M", 4));
        characters.add(new Renne("Comète", "F", 5));
        characters.add(new Renne("Cupidon", "F", 3));
        characters.add(new Renne("Éclair", "M", 7));
        // Lycanthropes
        characters.add(new Lycanthrope("Fenrir", "M", 40));
        characters.add(new Lycanthrope("Remus", "M", 35));
        characters.add(new Lycanthrope("Lupa", "F", 38));
        characters.add(new Lycanthrope("Sirius", "M", 42));
        characters.add(new Lycanthrope("Silas", "M", 25));
        // Bonshommes de neige
        characters.add(new BonshommeDeNeige("Olaf", "M", 2));
        characters.add(new BonshommeDeNeige("Frosty", "M", 3));
        characters.add(new BonshommeDeNeige("Crystal", "F", 1));
        characters.add(new BonshommeDeNeige("Neigeux", "M", 2));
        characters.add(new BonshommeDeNeige("Glacé", "M", 1));
        // Esprits
        characters.add(new Esprit("Boreas", "M", 500));
        characters.add(new Esprit("Gaia", "F", 1000));
        characters.add(new Esprit("Ether", "M", 800));
        characters.add(new Esprit("Notos", "M", 450));
        characters.add(new Esprit("Euros", "M", 600));

        // Ajout des personnages aux bâtiments, de manière aléatoire
        for (Personnage p : characters){
            int index = random.nextInt(this.currentBuildings.size());
            while (!this.currentBuildings.get(index).canAccept(p)){ // tant que le personnage ne peut rejoindre la batiment, on change de batiment
                index = random.nextInt(this.currentBuildings.size());
            }
            this.currentBuildings.get(index).join(p);
        }
    }


    // Méthodes associées au menu/IHM

    /**
     *  Passer la main au Père Noël (et donc à l’utilisateur) pour qu'il s'occupe du village du Père
     *  Noël (son nombre d’actions par intervalle est limité).
     *
     * @param maxActions le nombre maximal d'actions du tour
     */
    private void santaTurn(int maxActions) {
//      Scanner scanner = new Scanner(System.in);
        for (int i = 0; i < maxActions; i++) {
            System.out.println("\n" + Couleur.ANSI_GREEN_BACKGROUND + " > " + Couleur.ANSI_RESET
                    + Couleur.ANSI_GREEN + " Action " + (i + 1) + "/" + maxActions + " : 1) Examiner  2) Demander entretien  3) Transferer  4) Interagir avec l'horloge  0) Finir le tour" + Couleur.ANSI_RESET);
            int choice = scanner.nextInt();
            if (choice == 0) break;
            switch (choice) {

                case 1 -> {
                    Batiment b = chooseBuilding();
                    if (b != null) System.out.println(santa.examineBuilding(b));
                }
                case 2 -> {
                    Batiment b = chooseBuilding();
                    if (b != null) System.out.println(santa.requestCleaning(b));
                }
                case 3 -> {
                    System.out.println("Bâtiment source :");
                    Batiment source = chooseBuilding();
                    if (source == null) break;
                    Personnage p = chooseCharacter(source);
                    if (p == null) break;
                    System.out.println("Bâtiment de destination :");
                    Batiment destination = chooseBuilding();
                    if (destination != null) santa.transferCharacter(p, source, destination);
                }
                case 4 -> {
                    for(Batiment b : currentBuildings){
                        if(b instanceof TourHorloge turn){
                            turn.analyze(currentBuildings);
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

        Exterieur outside = new Exterieur(3000,100);
        Chalet maleChalet = new Chalet(200,10,"M");
        Chalet femaleChalet = new Chalet(200,10,"F");
        Enclos reindeerPen = new Enclos(100,3, Renne.class);
        Enclos spiritPen = new Enclos(100,3, Esprit.class);
        Enclos snowmanPen = new Enclos(100,3, BonshommeDeNeige.class);
        Enclos werewolfPen = new Enclos(100,3, Lycanthrope.class);
        Confiserie sweetShop = new Confiserie(50,5);
        Atelier workshop = new Atelier(50,10);
        BureauDePoste postOffice = new BureauDePoste(30,3);
        Ecole school = new Ecole(1000,30);
        Boutique shop = new Boutique(80,10);
        AireDeJeu playground = new AireDeJeu(150,20);
        Reserve storehouse = new Reserve(100, 50);
        sweetShop.setStorehouse(storehouse); // la confiserie nourrit les personnages avec la réserve du village
        MaisonPN santaHouse = new MaisonPN(50);
        TourHorloge clockTower = new TourHorloge(20);

        for (Batiment b : List.of(outside, maleChalet, femaleChalet, reindeerPen, spiritPen, snowmanPen, werewolfPen, sweetShop, workshop, postOffice, school, shop, playground, storehouse, santaHouse, clockTower)) {
            village.addBuilding(b);
        }

        village.addCharacters();

        boolean gameOver = false;
        for(int turn = 1; turn <= TURN_COUNT && !gameOver; turn++) {
            System.out.println(Couleur.ANSI_YELLOW_BACKGROUND + "===>> Tour " + turn + "/" + TURN_COUNT + " <<===" + Couleur.ANSI_RESET);

            village.displayCharacterCount();
            village.resetTemporaryStates();
            village.changeCharacterStates();
            village.changeCleanliness();
            village.restockFood();
            village.makeCharactersNoisy();
            village.deadlyEncounters();

            village.santaTurn(ACTIONS_PER_TURN);

            Thread.sleep(1000); //arrêt d'une seconde entre iterations

            // Check victoire / défaite
            int totalMagic = clockTower.countMagic(village.currentBuildings);
            if(totalMagic < DEFEAT_MAGIC_THRESHOLD){
                System.out.println(Couleur.ANSI_RED + "Magie du village trop basse ! (" + totalMagic + "<" + DEFEAT_MAGIC_THRESHOLD + ") - Vous avez Perdu !");
                gameOver = true;
            } else if(totalMagic > VICTORY_MAGIC_THRESHOLD){
                System.out.println(Couleur.ANSI_CYAN + "Magie du village très élevée ! (" + totalMagic + ">" + VICTORY_MAGIC_THRESHOLD + ") - Vous avez Gagné !");
                gameOver = true;
            }
        }
        if (!gameOver) {
            System.out.println(Couleur.ANSI_RED + "Nombre de tours dépassé ! ("+ TURN_COUNT + ") - Fin de partie !");
        }
    }
}
