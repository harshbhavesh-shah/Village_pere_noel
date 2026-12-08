package meutes;

enum Rang {
    ALPHA('α'), BETA('β'), GAMMA('γ'), DELTA('δ'), EPSILON('ε'), ZETA('ζ'),
    ETA('η'), THETA('θ'), IOTA('ι'), KAPPA('κ'), LAMBDA('λ'), MU('μ'),
    NU('ν'), XI('ξ'), OMICRON('ο'), PI('π'), RHO('ρ'), SIGMA('σ'),
    TAU('τ'), UPSILON('υ'), PHI('φ'), CHI('χ'), PSI('ψ'), OMEGA('ω');
    private final char lettre;
    Rang(char rang) { this.rang= rang; }
    public char getRang() { return rang; }
}