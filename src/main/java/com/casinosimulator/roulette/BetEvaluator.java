package com.casinosimulator.roulette;

public class BetEvaluator {
    private final RouletteWheel rouletteWheel;

    public BetEvaluator() {
        this.rouletteWheel = new RouletteWheel();
    }

    /**
     * Détermine si une mise est gagnante.
     *
     * @param mise mise du joueur
     * @param resultat numéro obtenu à la roulette
     * @return true si la mise est gagnante, false autrement
     */
    public boolean estGagnante(Bet mise, int resultat) {

        if (mise == null) {
            throw new IllegalArgumentException("La mise ne peut pas être nulle.");
        }

        if (resultat < 0 || resultat > 36) {
            throw new IllegalArgumentException("Le résultat doit être entre 0 et 36.");
        }

        return switch (mise.getType()) {

            case NUMERO ->
                    mise.getChoixNumero() == resultat;

            case ROUGE_NOIR ->
                    rouletteWheel.getCouleur(resultat) == mise.getChoixCouleur();

            case PAIR_IMPAIR -> {
                if (resultat == 0) {
                    yield false;
                }

                if (mise.getChoixParite() == Parite.PAIR) {
                    yield resultat % 2 == 0;
                } else {
                    yield resultat % 2 != 0;
                }
            }
        };
    }

    /**
     * Calcule le paiement total d'une mise.
     * Le paiement inclut la mise initiale.
     *
     * @param mise mise du joueur
     * @param resultat numéro obtenu à la roulette
     * @return paiement total en crédits
     */
    public long calculerGain(Bet mise, int resultat) {

        if (!estGagnante(mise, resultat)) {
            return 0;
        }

        return switch (mise.getType()) {

            case NUMERO -> mise.getMontant() * 36;

            case ROUGE_NOIR, PAIR_IMPAIR -> mise.getMontant() * 2;
        };
    }
}
