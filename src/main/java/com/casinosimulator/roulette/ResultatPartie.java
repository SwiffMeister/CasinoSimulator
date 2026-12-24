package com.casinosimulator.roulette;

public class ResultatPartie {

    private final int numero;
    private final RouletteCouleur couleur;
    private final boolean miseGagnante;
    private final long gain;
    private final long montantMise;

    public ResultatPartie(
            int numero,
            RouletteCouleur couleur,
            boolean miseGagnante,
            long gain,
            long montantMise) {

        this.numero = numero;
        this.couleur = couleur;
        this.miseGagnante = miseGagnante;
        this.gain = gain;
        this.montantMise = montantMise;
    }

    public int getNumero() {
        return numero;
    }

    public RouletteCouleur getCouleur() {
        return couleur;
    }

    public boolean estMiseGagnante() {
        return miseGagnante;
    }

    public long getGain() {
        return gain;
    }

    public long getMontantMise() {
        return montantMise;
    }
}
