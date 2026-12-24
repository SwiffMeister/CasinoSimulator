package com.casinosimulator.roulette;

public class Bet {

    private final long montant;
    private final BetType type;
    private final int choixNumero;
    private final RouletteCouleur choixCouleur;
    private final Parite choixParite;

    // Mise sur un numéro
    public Bet(long montant, int choixNumero) {
        validerMontant(montant);

        if (choixNumero < 0 || choixNumero > 36) {
            throw new IllegalArgumentException("Le numéro doit être entre 0 et 36.");
        }

        this.montant = montant;
        this.type = BetType.NUMERO;
        this.choixNumero = choixNumero;
        this.choixCouleur = null;
        this.choixParite = null;
    }

    // Mise sur une couleur
    public Bet(long montant, RouletteCouleur choixCouleur) {

        validerMontant(montant);

        if (choixCouleur == null || choixCouleur == RouletteCouleur.VERT) {
            throw new IllegalArgumentException(
                    "La couleur doit être ROUGE ou NOIR."
            );
        }

        this.montant = montant;
        this.type = BetType.ROUGE_NOIR;
        this.choixNumero = -1;
        this.choixCouleur = choixCouleur;
        this.choixParite = null;
    }

    // Mise sur la parité
    public Bet(long montant, Parite choixParite) {

        validerMontant(montant);

        if (choixParite == null) {
            throw new IllegalArgumentException(
                    "La parité ne peut pas être nulle."
            );
        }

        this.montant = montant;
        this.type = BetType.PAIR_IMPAIR;
        this.choixNumero = -1;
        this.choixCouleur = null;
        this.choixParite = choixParite;
    }

    // Validation du montant
    private void validerMontant(long montant) {
        if (montant <= 0) {
            throw new IllegalArgumentException(
                    "Le montant doit être supérieur à 0."
            );
        }
    }


    public long getMontant() {
        return montant;
    }

    public BetType getType() {
        return type;
    }

    public int getChoixNumero() {
        return choixNumero;
    }

    public RouletteCouleur getChoixCouleur() {
        return choixCouleur;
    }

    public Parite getChoixParite() {
        return choixParite;
    }
}
