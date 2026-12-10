package meutes;

import batiments.Enclos;
import java.util.*;

//éventuelle rassemblement des classes dans meutes avec celles du personnages (un seul Lycanthrope)
// sauf Colonie et CoupleAlpha?
//import personnages.Lycanthrope;
//import personnages.Rang;

public class Colonie {

    // Constantes de la simulation
    private static final double PROBABILITE_DISPERSION = 0.1;
    private static final double PROBABILITE_TRANSFORMATION = 0.1;
    private static final int NB_TOURS = 20;

    private static final Random random = new Random();

    //TODO: verifier si OK:
    // --Pour éviter les conflits, il n’y a qu’une seule meute à un
    // endroit donné même si elle peut être accompagnée de lycanthropes solitaires.
    // ET
    // --Une colonie de lycanthropes est constituée d’un ensemble de meutes proches
    // (toutes les meutes de lycanthropes au même endroit).
    // --Une seule meute par endroit/zone (clé = enclos)
    // --Une colonie doit donc posséder des meutes.
    private final Map<Enclos, Meute> meutes = new HashMap<>();

    // Lycanthropes solitaires (sans rang), regroupés par endroit
    private final Map<Enclos, List<Lycanthrope>> solitaires = new HashMap<>();

    public boolean ajouterMeute(Meute m, Enclos endroit) {
        if (meutes.containsKey(endroit)) {
            return false;
        }
        meutes.put(endroit, m);
        return true;
    }  // faux si l'endroit (l'enclos a deja une meute)
    // Cela utiliser pour... "Une seule meute par lieu, et les lycanthropes sans meute peuvent tout
    // de même se trouver dans le même enclos."

    //la Colonie "Elle doit permettre d’afficher les lycanthropes de toutes les meutes."
    public void afficherLycanthropes() {
        for (Map.Entry<Enclos, Meute> e : meutes.entrySet()) {
            System.out.println("Meute à " + e.getKey() + " :");
            e.getValue().afficherLycanthropes();
        }
        for (Map.Entry<Enclos, List<Lycanthrope>> e : solitaires.entrySet()) {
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
    public void disperser(Meute meute, Enclos endroit, Lycanthrope l) {
        if (l.getRang() != Rang.OMEGA && !l.aEchoueDefi()) return;
        meute.retirerLycanthrope(l);
        l.devenirSolitaire();                                  // rang = null
        solitaires.computeIfAbsent(endroit, key -> new ArrayList<>()).add(l);
    }

    //"il sera alors possible de les déplacer individuellement dans un autre endroit"
    public boolean deplacerSolitaire(Lycanthrope l, Enclos source, Enclos destination) {
        List<Lycanthrope> liste = solitaires.get(source);
        if (liste == null || !liste.contains(l) || !destination.peutAccueillir(l)) return false;
        source.retirerPersonnage(l);
        destination.rejoindre(l);
        liste.remove(l);
        solitaires.computeIfAbsent(destination, key -> new ArrayList<>()).add(l);
        return true;
        //TODO: A definir/Verifier: soit on "duplique" ces methodes soit les deux classes de Lycanthrope devient une seule, etc...
        // --> endroit.retirerPersonnage(l);
        // --> source.retirerPersonnage(l);
        // --> destination.rejoindre(l);
    }

    //Fondation des meutes
    /** Fonde une meute dans chaque endroit sans meute où un mâle et une femelle solitaires adultes sont réunis. */
    public void fonderMeutesSiPossible() {
        for (Map.Entry<Enclos, List<Lycanthrope>> entree : solitaires.entrySet()) {
            Enclos endroit = entree.getKey();
            List<Lycanthrope> groupeSolitaires = entree.getValue();

            if (aDejaUneMeute(endroit) || !Meute.contientCoupleFondateur(groupeSolitaires)) continue;
            fonderMeute(endroit, groupeSolitaires);
        }
    }

    private boolean aDejaUneMeute(Enclos endroit) {
        return meutes.containsKey(endroit);
    }

    /** Crée la meute avec tous les solitaires de l'endroit, qui cessent alors d'être solitaires. */
    private void fonderMeute(Enclos endroit, List<Lycanthrope> groupeSolitaires) {
        meutes.put(endroit, Meute.creerMeute(groupeSolitaires));   // creerMeute copie le groupe
        groupeSolitaires.clear();
    }
    //Fondation des meutes


    // Transformation en humain
    /** Quitter la colonie équivaut à la mort : retrait de la meute, des solitaires et de l'enclos. */
    private void quitterColonie(Lycanthrope l, Enclos endroit) {
        Meute m = meutes.get(endroit);
        if (m != null && m.contient(l)) m.retirerLycanthrope(l);          // réorganise le couple si besoin
        List<Lycanthrope> seuls = solitaires.get(endroit);
        if (seuls != null) seuls.remove(l);
        endroit.retirerPersonnage(l);
        //TODO: A definir: --> endroit.retirerPersonnage(l);
        // dupliquer methode pour retirer un personnage ou lycanthrope d'un endroit/batiment
        // --- equivalent a celle dans la classe Batiment coté TD3;
        // OU importer personnage.Lycanthrope pour utiliser cette methode (mais pas logique car c'est pas le meme "univers"??
        // OU faire meute.Lycanthope extend Personnage,etc --mais regler conflits (rassembler tout dans une seule classe Lycanthrope)...
    }

    //TODO: Verifier toutes les specifications a faire dans le sujet: 5. Colonie
    // Événements de chaque tour
    private void evenementsAleatoires(int tour) {
        for (Enclos endroit : new ArrayList<>(meutes.keySet())) {
            Meute meute = meutes.get(endroit);

            meute.decroitreRangs();

            if (saisonDesAmours(tour)) {
                for (Lycanthrope jeune : meute.lancerReproduction()) {
                    endroit.rejoindre(jeune);
                }
            }

            // copie de la liste : disperser() retire des éléments
            for (Lycanthrope l : new ArrayList<>(meute.getLycanthropes())) {
                if (random.nextDouble() < PROBABILITE_DISPERSION) {
                    disperser(meute, endroit, l);
                }
            }
            meute.declarerOmegas();
        }

        fonderMeutesSiPossible();

        // transformation en humain, meutes et solitaires confondus
        for (Enclos endroit : new ArrayList<>(endroits())) {
            for (Lycanthrope l : new ArrayList<>(lycanthropesDe(endroit))) {
                if (random.nextDouble() < PROBABILITE_TRANSFORMATION
                        && l.transformationEnHumain(random)) {
                    System.out.println(l + " quitte la colonie");
                    quitterColonie(l, endroit);
                }
            }
        }
    }//Événements aléatoires de chaque tour

    private boolean saisonDesAmours(int tour) {
        return tour % 10 < 3;
    }

    private Set<Enclos> endroits() {
        Set<Enclos> tousLesEndroits = new HashSet<>(meutes.keySet());
        tousLesEndroits.addAll(solitaires.keySet());
        return tousLesEndroits;
    }

    private List<Lycanthrope> lycanthropesDe(Enclos endroit) {
        List<Lycanthrope> resultat = new ArrayList<>();
        Meute m = meutes.get(endroit);
        if (m != null) resultat.addAll(m.getLycanthropes());
        resultat.addAll(solitaires.getOrDefault(endroit, List.of()));
        return resultat;
    }

//S’il n’y a pas déjà une classe qui s’en charge, la colonie de lycanthropes doit en plus avoir la
//méthode principale de l’application (point d’entrée de la simulation) qui est chargée de modéliser
//l’aspect temporel de la gestion de la colonie. À intervalle régulier, cette méthode doit :
//− déterminer si une nouvelle meute doit être créée et le faire le cas échéant ;
//− déterminer si la saison des amours est arrivée et, le cas échéant, lancer une reproduction ;
//− faire évoluer naturellement la hiérarchie des meutes ;
//− faire vieillir certains lycanthropes ;
//− générer des hurlements aléatoires entre certains lycanthropes ;
//− transformer quelques lycanthropes en humains.
    public static void main(String[] args) throws InterruptedException {
        Colonie colonie = new Colonie();

        // TODO : créer les enclos, les lycanthropes, les meutes, etc... apres:
        // colonie.ajouterMeute(meute, enclos);

        //TODO: faire affichage etc, comme pour VillagePN...
        for (int tour = 1; tour <= NB_TOURS; tour++) {
            System.out.println("=== Tour " + tour + " ===");
            colonie.evenementsAleatoires(tour);
            colonie.afficherLycanthropes();
            Thread.sleep(1000);
        }
    }
}