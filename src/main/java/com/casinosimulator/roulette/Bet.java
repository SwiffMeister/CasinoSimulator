package com.casinosimulator.roulette;

public class Bet {

    private final long montant;
    private final BetType type;
    private final int choixNumero;
    private final RouletteCouleur choixCouleur;

    public Bet(long montant, BetType type, int choixNumero, RouletteCouleur choixCouleur) {
        if (montant <=0) {
            throw new IllegalArgumentException("Le montant doit être supérieur à 0.");
        }

        this.montant = montant;
        this.type = type;
        this.choixNumero = choixNumero;
        this.choixCouleur = choixCouleur;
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


}
