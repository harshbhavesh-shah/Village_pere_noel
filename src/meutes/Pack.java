package meutes;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public final class Pack {

    // TODO : le Rank des déchus dépend du résultat du conflit (règles à valider)
    private static final Rank Rank_DECHU = Rank.BETA;

    private CoupleAlpha couple;   // pas final : remplacé par un nouvel objet quand un nouveau couple se forme
    private final List<Werewolf> Werewolfs = new ArrayList<>();

    private Pack() { }           // création uniquement via createPack

    // ---------- Fondation ----------
    /** Vrai si le groupe contient au moins un mâle adulte et une femelle adulte. */
    public static boolean contientCoupleFondateur(List<Werewolf> groupe) {
        return adultes(groupe, true).findAny().isPresent()
                && adultes(groupe, false).findAny().isPresent();
    }

    /** Crée une meute : le plus fort mâle adulte devient α, sa compagne est la plus forte femelle adulte,
     *  les autres reçoivent un Rank selon leur force. Le groupe est copié. */
    public static Pack createPack(List<Werewolf> groupe) {
        if (!contientCoupleFondateur(groupe)) {
            throw new IllegalArgumentException("Il faut au moins un mâle et une femelle adultes");
        }
        Pack pack = new Pack();
        pack.Werewolfs.addAll(groupe);
        pack.constituerCouple(pack.plusFortAdulte(true).orElseThrow());
        pack.attribuerRanksAuxAutres();
        return pack;
    }

    private void attribuerRanksAuxAutres() {
        List<Werewolf> autres = Werewolfs.stream()
                .filter(l -> !estDuCouple(l))
                .sorted(Comparator.comparingInt(Werewolf::getForce).reversed())
                .toList();
        for (int i = 0; i < autres.size(); i++) {
            int indice = Math.min(i + 1, Rank.OMEGA.ordinal());   // BETA, GAMMA, ... borné à OMEGA
            autres.get(i).setRank(Rank.values()[indice]);
        }
    }

    /** Constitue un nouveau couple autour d'un mâle α et déchoit l'éventuel ancien couple. */
    public void constituerCouple(Werewolf nouveauMaleAlpha) {
        if (!Werewolfs.contains(nouveauMaleAlpha)) throw new IllegalArgumentException("Hors meute");
        if (!nouveauMaleAlpha.estMale() || !nouveauMaleAlpha.estAdulte())
            throw new IllegalArgumentException("Le mâle α doit être un mâle adulte");

        // trouver la femelle aavnt de modifier quoi que ce soit donc un échec laisse la meute intacte
        Werewolf femelle = plusFortAdulte(false)
                .orElseThrow(() -> new IllegalStateException("Aucune femelle adulte"));

        // déchoir l'ancien couple (la femelle prend le Rank de son ancien conjoint)
        if (couple != null) {
            couple.getMale().setRank(Rank_DECHU);
            couple.getFemelle().setRank(couple.getMale().getRank());
        }

        // promouvoir puis remplacer l'objet
        nouveauMaleAlpha.setRank(Rank.ALPHA);
        femelle.setRank(Rank.ALPHA);
        this.couple = new CoupleAlpha(nouveauMaleAlpha, femelle);
    }

    private boolean estDuCouple(Werewolf l) {
        return couple != null && (l == couple.getMale() || l == couple.getFemelle());
    }

    public void ajouter(Werewolf l) { Werewolfs.add(l); }

    public boolean contient(Werewolf l) { return Werewolfs.contains(l); }

    public List<Werewolf> getWerewolfs() { return Collections.unmodifiableList(Werewolfs); }

    /** Retire un lycanthrope ; si le couple α est touché, un nouveau couple est reconstitué si possible. */
    public void retirerWerewolf(Werewolf l) {
        boolean etaitDuCouple = estDuCouple(l);
        Werewolfs.remove(l);
        if (!etaitDuCouple) return;

        Optional<Werewolf> male = plusFortAdulte(true);
        if (male.isPresent() && plusFortAdulte(false).isPresent()) {
            constituerCouple(male.get());
        } else {
            couple = null;
        }
    }

    // Hiérarchie et reproduction
    /** Fait décroître naturellement le Rank des lycanthropes (hors couple α). */
    public void decreaseRanks() {
        for (Werewolf l : Werewolfs) {
            if (!estDuCouple(l)) l.decreaseRank();
        }
    }

    /** Déclare ω le lycanthrope le plus faible de la meute (hors couple α), s'il n'y en a pas déjà un. */
    public void declarerOmegas() {
        boolean omegaPresent = Werewolfs.stream().anyMatch(l -> l.getRank() == Rank.OMEGA);
        if (omegaPresent) return;

        Werewolfs.stream()
                .filter(l -> !estDuCouple(l))
                .min(Comparator.comparingInt(Werewolf::getForce))
                .ifPresent(l -> l.setRank(Rank.OMEGA));
    }

    /** Lance une reproduction du couple α ; les jeunes rejoignent la meute et sont renvoyés.
     * @param random source d'aléatoire
     * @return les jeunes nés */
    public List<Werewolf> lancerReproduction(Random random) {
        if (couple == null) return List.of();
        boolean betaPresent = Werewolfs.stream().anyMatch(l -> l.getRank() == Rank.BETA);
        Rank RankJeunes = betaPresent ? Rank.GAMMA : Rank.BETA;   // γ, ou β s'il n'y en a pas encore
        List<Werewolf> jeunes = couple.seReproduire(random, RankJeunes);
        Werewolfs.addAll(jeunes);
        return jeunes;
    }

    /** Un mâle adulte défie le mâle α : s'il est plus fort, il devient α ; sinon il échoue.
     * @return true si le défi est gagné */
    public boolean defierMaleAlpha(Werewolf challenger) {
        if (couple == null || !contient(challenger) || !challenger.estMale()
                || !challenger.estAdulte() || estDuCouple(challenger)) {
            return false;
        }
        if (challenger.getForce() > couple.getMale().getForce()) {
            constituerCouple(challenger);
            return true;
        }
        challenger.marquerEchecDefi();
        return false;
    }

    @Override
    public String toString() {
        return "Meute[couple α=" + couple + ", effectif=" + Werewolfs.size() + "]";
    }

    public String afficherWerewolfs() {
        return Werewolfs.stream().map(Werewolf::toString).collect(Collectors.joining("\n"));
    }

    private static Stream<Werewolf> adultes(List<Werewolf> groupe, boolean male) {
        return groupe.stream()
                .filter(l -> l.estAdulte() && (male ? l.estMale() : l.estFemelle()));
    }

    private Optional<Werewolf> plusFortAdulte(boolean male) {
        return adultes(Werewolfs, male).max(Comparator.comparingInt(Werewolf::getForce));
    }
}

////Une meute doit posséder les caractéristiques suivantes :
////− un couple α ;
////− des lycanthropes.
////
////Elle doit permettre :
////− d'afficher ses caractéristiques ;
////− d'afficher les caractéristiques des lycanthropes qu'elle contient ;
////- de créer une nouvelle hiérarchie de meute avec un ensemble de lycanthropes ;
////− de constituer un couple α en fonction d’un mâle α (et de déchoir l’éventuel ancien couple) ;
////− de lancer une reproduction de lycanthropes ;
////− de décroitre les rangs de domination des lycanthropes de la meute naturellement ;
////− de déclarer les lycanthropes ω ;
////− d’ajouter et d’enlever des lycanthropes
