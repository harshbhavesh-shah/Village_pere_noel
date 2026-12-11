package meutes;

import java.util.*;

//éventuel rassemblement des classes dans Packs avec celles du personnages (un seul Lycanthrope)
// le cas échéant seuls Endroit et meutes.Lycanthrope devront être remplacés ;
// le reste de Colonie reste inchangé.
//import personnages.Werewolf;
//import personnages.Rank;
//Endroit dans package meutes -- sinon Enclosure dans Buildings

public class Colony {

    // Constantes de la simulation
    private static final double PROBABILITE_DISPERSION = 0.1;
    private static final double PROBABILITE_TRANSFORMATION = 0.1;
    private static final int NB_TOURS = 20;

    private static final Random random = new Random();

    private final Map<Location, Pack> packs = new HashMap<>();

    // Lycanthropes solitaires (sans Rank), regroupés par endroit
    private final Map<Location, List<Werewolf>> solitaires = new HashMap<>();

    public boolean ajouterPack(Pack m, Location location) {
        if (packs.containsKey(location)) {
            return false;
        }
        packs.put(location, m);
        return true;
    }  // faux si l'endroit (l'Endroit a deja une meute)
    // Cela utiliser pour... "Une seule meute par lieu, et les lycanthropes sans meute peuvent tout
    // de même se trouver dans le même Endroit."

    //la Colonie "Elle doit permettre d’afficher les lycanthropes de toutes les meutes."
    public void afficherWerewolfs() {
        for (Map.Entry<Location, Pack> e : packs.entrySet()) {
            System.out.println("Meute à " + e.getKey() + " :");
            e.getValue().afficherWerewolfs();
        }
        for (Map.Entry<Location, List<Werewolf>> e : solitaires.entrySet()) {
            if (e.getValue().isEmpty()) continue;
            System.out.println("Solitaires à " + e.getKey() + " :");
            e.getValue().forEach(l -> System.out.println("  - " + l));
        }
    }

    // Lycanthropes solitaires
    // Seuls les ω et les lycanthropes ayant échoué à un défi peuvent se disperser.
    //"De temps en temps, il arrive que les lycanthropes ω et les lycanthropes ayant échoués lors d’un
    //conflit pour devenir mâle α se dispersent pour devenir solitaires (il sera alors possible de les
    //déplacer individuellement dans un autre endroit)"
    public void disperser(Pack pack, Location location, Werewolf l) {
        if (l.getRank() != Rank.OMEGA && !l.hasFailedChallenge()) return;
        pack.retirerWerewolf(l);
        l.becomeLoner();                                  // Rank = null
        solitaires.computeIfAbsent(location, key -> new ArrayList<>()).add(l);
    }

    //"il sera alors possible de les déplacer individuellement dans un autre endroit"
    public boolean deplacerSolitaire(Werewolf l, Location source, Location destination) {
        List<Werewolf> liste = solitaires.get(source);
        if (liste == null || !liste.contains(l) || !destination.peutAccueillir(l)) return false;
        source.retirerPersonnage(l);
        destination.rejoindre(l);
        liste.remove(l);
        solitaires.computeIfAbsent(destination, key -> new ArrayList<>()).add(l);
        return true;
    }

    //Fondation des meutes
    /** Fonde une meute dans chaque endroit sans meute où un mâle et une femelle solitaires adultes sont réunis. */
    public void fonderPacksSiPossible() {
        for (Map.Entry<Location, List<Werewolf>> entree : solitaires.entrySet()) {
            Location location = entree.getKey();
            List<Werewolf> groupeSolitaires = entree.getValue();

            if (aDejaUnePack(location) || !Pack.contientCoupleFondateur(groupeSolitaires)) continue;
            fonderPack(location, groupeSolitaires);
        }
    }

    private boolean aDejaUnePack(Location location) {
        return packs.containsKey(location);
    }

    /** Crée la meute avec tous les solitaires de l'endroit, qui cessent alors d'être solitaires. */
    private void fonderPack(Location location, List<Werewolf> groupeSolitaires) {
        packs.put(location, Pack.createPack(groupeSolitaires));   // creerPack copie le groupe
        groupeSolitaires.clear();
    }
    //Fondation des meutes


    // Transformation en humain
    /** Quitter la colonie équivaut à la mort : retrait de la meute, des solitaires et de l'Endroit. */
    private void quitterColonie(Werewolf l, Location location) {
        Pack m = packs.get(location);
        if (m != null && m.contient(l)) m.retirerWerewolf(l);          // réorganise le couple si besoin
        List<Werewolf> seuls = solitaires.get(location);
        if (seuls != null) seuls.remove(l);
        location.retirerPersonnage(l);
    }

    //TODO: Verifier toutes les specifications a faire dans le sujet: 5. Colonie
    // Événements de chaque tour
    private void evenementsAleatoires(int tour) {
        for (Location location : new ArrayList<>(packs.keySet())) {
            Pack Pack = packs.get(location);

            Pack.decreaseRanks();

            if (saisonDesAmours(tour)) {
                for (Werewolf jeune : Pack.lancerReproduction(random)) {
                    location.rejoindre(jeune);
                }
            }

            // copie de la liste : disperser() retire des éléments
            for (Werewolf l : new ArrayList<>(Pack.getWerewolfs())) {
                if (random.nextDouble() < PROBABILITE_DISPERSION) {
                    disperser(Pack, location, l);
                }
            }
            Pack.declarerOmegas();
        }

        fonderPacksSiPossible();

        // transformation en humain, meutes et solitaires confondus
        for (Location location : new ArrayList<>(endroits())) {
            for (Werewolf l : new ArrayList<>(WerewolfsDe(location))) {
                if (random.nextDouble() < PROBABILITE_TRANSFORMATION
                        && l.transform(random)) {
                    System.out.println(l + " quitte la colonie");
                    quitterColonie(l, location);
                }
            }
        }
    }//Événements aléatoires de chaque tour

    private boolean saisonDesAmours(int tour) {
        return tour % 10 < 3;
    }

    private Set<Location> endroits() {
        Set<Location> tousLesLocations = new HashSet<>(packs.keySet());
        tousLesLocations.addAll(solitaires.keySet());
        return tousLesLocations;
    }

    private List<Werewolf> WerewolfsDe(Location location) {
        List<Werewolf> resultat = new ArrayList<>();
        Pack m = packs.get(location);
        if (m != null) resultat.addAll(m.getWerewolfs());
        resultat.addAll(solitaires.getOrDefault(location, List.of()));
        return resultat;
    }

//À intervalle régulier, cette méthode doit :
//− déterminer si une nouvelle meute doit être créée et le faire le cas échéant ;
//− déterminer si la saison des amours est arrivée et, le cas échéant, lancer une reproduction ;
//− faire évoluer naturellement la hiérarchie des meutes ;
//− faire vieillir certains lycanthropes ;
//− générer des hurlements aléatoires entre certains lycanthropes ;
//− transformer quelques lycanthropes en humains.
    public static void main(String[] args) throws InterruptedException {
        Colony colony = new Colony();

        // TODO : créer les Endroit, les Werewolfs, les meutes, etc... :
        // colonie.ajouterPack(pack, Endroit);

        //TODO: faire affichage etc, comme pour VillagePN...
        for (int tour = 1; tour <= NB_TOURS; tour++) {
            System.out.println("=== Tour " + tour + " ===");
            colony.evenementsAleatoires(tour);
            colony.afficherWerewolfs();
            Thread.sleep(1000);
        }
    }
}