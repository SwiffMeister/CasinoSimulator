package com.casinosimulator.roulette;

import com.casinosimulator.wallet.Wallet;

public class RouletteGame {

    private final Wallet portefeuille;
    private final RouletteWheel roulette;
    private final BetEvaluator evaluateur;

    public RouletteGame(
            Wallet portefeuille,
            RouletteWheel roulette,
            BetEvaluator evaluateur) {

        if (portefeuille == null || roulette == null || evaluateur == null) {
            throw new IllegalArgumentException(
                    "Les dépendances ne peuvent pas être nulles."
            );
        }

        this.portefeuille = portefeuille;
        this.roulette = roulette;
        this.evaluateur = evaluateur;
    }

    public ResultatPartie jouer(Bet mise) {

        if (mise == null) {
            throw new IllegalArgumentException(
                    "La mise ne peut pas être nulle."
            );
        }

        portefeuille.retirer(mise.getMontant());

        int numero = roulette.spin();

        RouletteCouleur couleur = roulette.getCouleur(numero);

        boolean miseGagnante = evaluateur.estGagnante(mise, numero);

        long gain = evaluateur.calculerGain(mise, numero);

        if (gain > 0) {
            portefeuille.deposer(gain);
        }

        return new ResultatPartie(
                numero,
                couleur,
                miseGagnante,
                gain,
                mise.getMontant()
        );
    }
}
