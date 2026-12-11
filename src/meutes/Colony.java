package meutes;

import java.util.*;

//Éventuel rassemblement des classes dans Packs avec celles du personnages (un seul Lycanthrope)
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

    /** Ajoute une meute à un endroit ; une seule meute par endroit est autorisée.
     * @param pack la meute à ajouter
     * @param location l'endroit où elle s'installe
     * @return false si l'endroit possède déjà une meute */
    public boolean addPack(Pack pack, Location location) {
        if (packs.containsKey(location)) {
            return false;
        }
        packs.put(location, pack);
        return true;
    }  // faux si l'endroit (l'Endroit a deja une meute)
    // Cela utiliser pour... "Une seule meute par lieu, et les lycanthropes sans meute peuvent tout
    // de même se trouver dans le même Endroit."

    //la Colonie "Elle doit permettre d’afficher les lycanthropes de toutes les meutes."
    /** Affiche les lycanthropes de toutes les meutes, puis les solitaires de chaque endroit. */
    public void displayWerewolfs() {
        for (Map.Entry<Location, Pack> e : packs.entrySet()) {
            System.out.println("Meute à " + e.getKey() + " :");
            e.getValue().displayWerewolves();
        }
        for (Map.Entry<Location, List<Werewolf>> e : solitaires.entrySet()) {
            if (e.getValue().isEmpty()) continue;
            System.out.println("Solitaires à " + e.getKey() + " :");
            e.getValue().forEach(l -> System.out.println("  - " + l));
        }
    }

    // Lycanthropes solitaires
    // Seuls les ω et les lycanthropes ayant échoué à un défi peuvent se disperse.
    //"De temps en temps, il arrive que les lycanthropes ω et les lycanthropes ayant échoués lors d’un
    //conflit pour devenir mâle α se dispersent pour devenir solitaires (il sera alors possible de les
    //déplacer individuellement dans un autre endroit)"
    /** Disperse un lycanthrope de sa meute pour en faire un solitaire (seulement s'il est ω ou a échoué à un défi).
     * @param pack la meute d'origine
     * @param location l'endroit où se trouve la meute
     * @param w le lycanthrope à disperser */
    public void disperse(Pack pack, Location location, Werewolf w) {
        if (w.getRank() != Rank.OMEGA && !w.hasFailedChallenge()) return;
        pack.removeWerewolf(w);
        w.becomeLoner();                                  // Rank = null
        solitaires.computeIfAbsent(location, key -> new ArrayList<>()).add(w);
    }

    //"il sera alors possible de les déplacer individuellement dans un autre endroit"
    /** Déplace un lycanthrope solitaire d'un endroit à un autre.
     * @param w le solitaire à déplacer
     * @param source w'endroit de départ
     * @param destination w'endroit d'arrivée
     * @return false si le déplacement est refusé */
    public boolean moveLoner(Werewolf w, Location source, Location destination) {
        List<Werewolf> liste = solitaires.get(source);
        if (liste == null || !liste.contains(w) || !destination.peutAccueillir(w)) return false;
        source.retirerPersonnage(w);
        destination.rejoindre(w);
        liste.remove(w);
        solitaires.computeIfAbsent(destination, key -> new ArrayList<>()).add(w);
        return true;
    }

    //Fondation des meutes
    /** Fonde une meute dans chaque endroit sans meute où un mâle et une femelle solitaires adultes sont réunis. */
    public void foundPacksIfPossible() {
        for (Map.Entry<Location, List<Werewolf>> entree : solitaires.entrySet()) {
            Location location = entree.getKey();
            List<Werewolf> groupeSolitaires = entree.getValue();

            if (hasPack(location) || !Pack.hasFoundingCouple(groupeSolitaires)) continue;
            foundPack(location, groupeSolitaires);
        }
    }

    /** Indique si un endroit possède déjà une meute.
     * @param location l'endroit à tester
     * @return true s'il y a déjà une meute */
    private boolean hasPack(Location location) {
        return packs.containsKey(location);
    }

    /** Crée la meute avec tous les solitaires de l'endroit, qui cessent alors d'être solitaires.
     * @param location l'endroit de la nouvelle meute
     * @param lonerGroup les solitaires présents (vidé après la fondation) */
    private void foundPack(Location location, List<Werewolf> lonerGroup) {
        packs.put(location, Pack.createPack(lonerGroup));   // creerPack copie le groupe
        lonerGroup.clear();
    }
    //Fondation des meutes


    // Transformation en humain
    /** Retire un lycanthrope de la meute, des solitaires et de l'endroit (équivalent à sa mort).
     * @param w le lycanthrope qui part
     * @param location l'endroit qu'il quitte */
    private void leaveColony(Werewolf w, Location location) {
        Pack m = packs.get(location);
        if (m != null && m.contains(w)) m.removeWerewolf(w);          // réorganise le couple si besoin
        List<Werewolf> seuls = solitaires.get(location);
        if (seuls != null) seuls.remove(w);
        location.retirerPersonnage(w);
    }

    //TODO: Verifier toutes les specifications a faire dans le sujet: 5. Colonie
    // Événements de chaque tour
    /** Applique les événements aléatoires d'un tour : rangs, reproduction, dispersion, fondation de meutes, transformation en humain.
     * @param turn le numéro du tour courant */
    private void randomEvents(int turn) {
        for (Location location : new ArrayList<>(packs.keySet())) {
            Pack pack = packs.get(location);

            pack.decreaseRanks();

            if (isMatingSeason(turn)) {
                for (Werewolf jeune : pack.startReproduction(random)) {
                    location.rejoindre(jeune);
                }
            }

            // copie de la liste : disperse() retire des éléments
            for (Werewolf l : new ArrayList<>(pack.getWerewolfs())) {
                if (random.nextDouble() < PROBABILITE_DISPERSION) {
                    disperse(pack, location, l);
                }
            }
            pack.declareOmegas();
        }

        foundPacksIfPossible();

        // transformation en humain, meutes et solitaires confondus
        for (Location location : new ArrayList<>(locations())) {
            for (Werewolf l : new ArrayList<>(werewolvesAt(location))) {
                if (random.nextDouble() < PROBABILITE_TRANSFORMATION
                        && l.transform(random)) {
                    System.out.println(l + " quitte la colonie");
                    leaveColony(l, location);
                }
            }
        }
    }//Événements aléatoires de chaque tour

    /** Indique si le tour courant se situe dans la saison des amours.
     * @param turn le numéro du tour courant
     * @return true si la reproduction est permise */
    private boolean isMatingSeason(int turn) {
        return turn % 10 < 3;
    }


    /** Renvoie tous les endroits occupés par une meute ou des solitaires.
     * @return l'ensemble des endroits concernés */
    private Set<Location> locations() {
        Set<Location> tousLesLocations = new HashSet<>(packs.keySet());
        tousLesLocations.addAll(solitaires.keySet());
        return tousLesLocations;
    }

    /** Renvoie les lycanthropes d'un endroit, meute et solitaires confondus.
     * @param location l'endroit concerné
     * @return la liste des lycanthropes présents */
    private List<Werewolf> werewolvesAt(Location location) {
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
        // colonie.addPack(pack, Endroit);

        //TODO: faire affichage etc, comme pour VillagePN...
        for (int tour = 1; tour <= NB_TOURS; tour++) {
            System.out.println("=== Tour " + tour + " ===");
            colony.randomEvents(tour);
            colony.displayWerewolfs();
            Thread.sleep(1000);
        }
    }
}