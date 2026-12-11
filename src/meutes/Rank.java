package meutes;

enum Rank {
    ALPHA('α'), BETA('β'), GAMMA('γ'), DELTA('δ'), EPSILON('ε'), ZETA('ζ'),
    ETA('η'), THETA('θ'), IOTA('ι'), KAPPA('κ'), LAMBDA('λ'), MU('μ'),
    NU('ν'), XI('ξ'), OMICRON('ο'), PI('π'), RHO('ρ'), SIGMA('σ'),
    TAU('τ'), UPSILON('υ'), PHI('φ'), CHI('χ'), PSI('ψ'), OMEGA('ω');
    private final char rank;
    Rank(char rank) { this.rank= rank; }
    public char getRank() { return rank; }

    public boolean dominates(Rank anotherWerewolf) {
        return this.compareTo(anotherWerewolf) < 0;
    }

    /**
     * Diminue le rang d'un niveau, sans descendre en dessous de OMEGA.
     *
     * @return le rang immédiatement inférieur, ou OMEGA si le rang actuel
     *         est déjà le plus bas
     */
    public Rank decrease() {                    // pour "décroître naturellement"
        if (this == ALPHA || this == OMEGA) return this;
        return values()[ordinal() + 1];
    }
}