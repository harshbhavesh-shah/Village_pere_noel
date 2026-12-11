package meutes;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public final class Pack {

    private static final Rank Rank_DECHU = Rank.BETA;

    private CoupleAlpha couple;   // pas final : remplacé par un nouvel objet quand un nouveau couple se forme
    private final List<Werewolf> Werewolfs = new ArrayList<>();

    private Pack() { } // création uniquement via createPack

    /** Vrai si le groupe contains au moins un mâle adulte et une femelle adulte.
     * @param group le groupe à tester
     * @return true si une meute peut être fondée */
    public static boolean hasFoundingCouple(List<Werewolf> group) {
        return genreAdultes(group, true).findAny().isPresent()
                && genreAdultes(group, false).findAny().isPresent();
    }

    /** Crée une meute : le plus fort mâle adulte devient α, sa compagne est la plus forte femelle adulte,
     *  les autres reçoivent un rang selon leur force. Le groupe est copié.
     * @param group les lycanthropes fondateurs
     * @return la nouvelle meute
     * @throws IllegalArgumentException s'il n'y a pas un mâle et une femelle genreAdultes */
    public static Pack createPack(List<Werewolf> group) {
        if (!hasFoundingCouple(group)) {
            throw new IllegalArgumentException("Il faut au moins un mâle et une femelle genreAdultes");
        }
        Pack pack = new Pack();
        pack.Werewolfs.addAll(group);
        pack.formCouple(pack.strongestAdult(true).orElseThrow());
        pack.assignRanksToOthers();
        return pack;
    }

    /** Attribue un rang décroissant selon leur force aux lycanthropes hors couple α (β, γ, ... borné à ω). */
    private void assignRanksToOthers() {
        List<Werewolf> autres = Werewolfs.stream()
                .filter(l -> !isInCouple(l))
                .sorted(Comparator.comparingInt(Werewolf::getForce).reversed())
                .toList();
        for (int i = 0; i < autres.size(); i++) {
            int indice = Math.min(i + 1, Rank.OMEGA.ordinal());   // BETA, GAMMA, ... borné à OMEGA
            autres.get(i).setRank(Rank.values()[indice]);
        }
    }

    /** Constitue un nouveau couple autour d'un mâle α et déchoit l'éventuel ancien couple.
     * @param newAlphaMale le mâle adulte de la meute qui devient α
     * @throws IllegalArgumentException s'il n'appartient pas à la meute ou n'est pas un mâle adulte
     * @throws IllegalStateException s'il n'y a aucune femelle adulte */
    public void formCouple(Werewolf newAlphaMale) {
        if (!Werewolfs.contains(newAlphaMale)) throw new IllegalArgumentException("Hors meute");
        if (!newAlphaMale.estMale() || !newAlphaMale.estAdulte())
            throw new IllegalArgumentException("Le mâle α doit être un mâle adulte");

        // trouver la femelle aavnt de modifier quoi que ce soit donc un échec laisse la meute intacte
        Werewolf femelle = strongestAdult(false)
                .orElseThrow(() -> new IllegalStateException("Aucune femelle adulte"));

        // déchoir l'ancien couple (la femelle prend le Rank de son ancien conjoint)
        if (couple != null) {
            couple.getMale().setRank(Rank_DECHU);
            couple.getFemale().setRank(couple.getMale().getRank());
        }

        // promouvoir puis remplacer l'objet
        newAlphaMale.setRank(Rank.ALPHA);
        femelle.setRank(Rank.ALPHA);
        this.couple = new CoupleAlpha(newAlphaMale, femelle);
    }

    /** Indique si un lycanthrope fait partie du couple α.
     * @param w le lycanthrope à tester
     * @return true s'il est le mâle ou la femelle α */
    private boolean isInCouple(Werewolf w) {
        return couple != null && (w == couple.getMale() || w == couple.getFemale());
    }

    /** Ajoute un lycanthrope à la meute.
     * @param w le lycanthrope à ajouter */
    public void add(Werewolf w) { Werewolfs.add(w); }


    /** Indique si un lycanthrope appartient à la meute.
     * @param w le lycanthrope à tester
     * @return true s'il est dans la meute */
    public boolean contains(Werewolf w) { return Werewolfs.contains(w); }

    /** Renvoie les lycanthropes de la meute, en lecture seule.
     * @return une vue non modifiable de la liste */
    public List<Werewolf> getWerewolfs() { return Collections.unmodifiableList(Werewolfs); }

    /** Retire un lycanthrope ; si le couple α est touché, un nouveau couple est reconstitué si possible.
     * @param w le lycanthrope à retirer */
    public void removeWerewolf(Werewolf w) {
        boolean etaitDuCouple = isInCouple(w);
        Werewolfs.remove(w);
        if (!etaitDuCouple) return;

        Optional<Werewolf> male = strongestAdult(true);
        if (male.isPresent() && strongestAdult(false).isPresent()) {
            formCouple(male.get());
        } else {
            couple = null;
        }
    }

    // Hiérarchie et reproduction
    /** Fait décroître naturellement le Rank des lycanthropes (hors couple α). */
    public void decreaseRanks() {
        for (Werewolf l : Werewolfs) {
            if (!isInCouple(l)) l.decreaseRank();
        }
    }

    /** Déclare ω le lycanthrope le plus faible de la meute (hors couple α), s'il n'y en a pas déjà un. */
    public void declareOmegas() {
        boolean omegaPresent = Werewolfs.stream().anyMatch(l -> l.getRank() == Rank.OMEGA);
        if (omegaPresent) return;

        Werewolfs.stream()
                .filter(l -> !isInCouple(l))
                .min(Comparator.comparingInt(Werewolf::getForce))
                .ifPresent(l -> l.setRank(Rank.OMEGA));
    }

    /** Lance une reproduction du couple α ; les jeunes rejoignent la meute et sont renvoyés.
     * @param random source d'aléatoire
     * @return les jeunes nés */
    public List<Werewolf> startReproduction(Random random) {
        if (couple == null) return List.of();
        boolean betaPresent = Werewolfs.stream().anyMatch(l -> l.getRank() == Rank.BETA);
        Rank rankJeunes = betaPresent ? Rank.GAMMA : Rank.BETA;   // γ, ou β s'il n'y en a pas encore
        List<Werewolf> jeunes = couple.seReproduire(random, rankJeunes);
        Werewolfs.addAll(jeunes);
        return jeunes;
    }

    /** Un mâle adulte défie le mâle α : s'il est plus fort, il devient α ; sinon il échoue.
     * @return true si le défi est gagné */
    public boolean challengeMaleAlpha(Werewolf challenger) {
        if (couple == null || !contains(challenger) || !challenger.estMale()
                || !challenger.estAdulte() || isInCouple(challenger)) {
            return false;
        }
        if (challenger.getForce() > couple.getMale().getForce()) {
            formCouple(challenger);
            return true;
        }
        challenger.marquerEchecDefi();
        return false;
    }

    @Override
    public String toString() {
        return "Meute[couple α=" + couple + ", effectif=" + Werewolfs.size() + "]";
    }

    /** Renvoie la liste des lycanthropes sous forme de texte, un par ligne.
     * @return le texte à afficher */
    public String displayWerewolves() {
        return Werewolfs.stream().map(Werewolf::toString).collect(Collectors.joining("\n"));
    }

    /** Filtre les genreAdultes d'un groupe selon leur sexe.
     * @param group le groupe de lycanthropes
     * @param male true pour les mâles, false pour les femelles
     * @return le flux des genreAdultes correspondants */
    private static Stream<Werewolf> genreAdultes(List<Werewolf> group, boolean male) {
        return group.stream()
                .filter(l -> l.estAdulte() && (male ? l.estMale() : l.estFemelle()));
    }

    /** Renvoie le plus fort adulte du sexe demandé dans la meute.
     * @param male true pour les mâles, false pour les femelles
     * @return le plus fort adulte, ou vide s'il n'y en a pas */
    private Optional<Werewolf> strongestAdult(boolean male) {
        return genreAdultes(Werewolfs, male).max(Comparator.comparingInt(Werewolf::getForce));
    }
}

////Une meute doit posséder les caractéristiques suivantes :
////− un couple α ;
////− des lycanthropes.
////
////Elle doit permettre :
////− d'afficher ses caractéristiques ;
////− d'afficher les caractéristiques des lycanthropes qu'elle contains ;
////- de créer une nouvelle hiérarchie de meute avec un ensemble de lycanthropes ;
////− de constituer un couple α en fonction d’un mâle α (et de déchoir l’éventuel ancien couple) ;
////− de lancer une reproduction de lycanthropes ;
////− de décroitre les rangs de domination des lycanthropes de la meute naturellement ;
////− de déclarer les lycanthropes ω ;
////− d’ajouter et d’enlever des lycanthropes
