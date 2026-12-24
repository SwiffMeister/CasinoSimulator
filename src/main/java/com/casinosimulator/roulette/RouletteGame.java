package com.casinosimulator.roulette;

import com.casinosimulator.wallet.Wallet;

import java.util.ArrayList;
import java.util.List;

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

    // Jouer avec une seule mise.
    public ResultatPartie jouer(Bet mise) {

        if (mise == null) {
            throw new IllegalArgumentException(
                    "La mise ne peut pas être nulle."
            );
        }

        return jouerTour(List.of(mise)).get(0);
    }

    // Jouer avec plusieurs mises sur un seul tour.
    public List<ResultatPartie> jouerTour(List<Bet> mises) {

        if (mises == null || mises.isEmpty()) {
            throw new IllegalArgumentException(
                    "La liste des mises ne peut pas être vide ou nulle."
            );
        }

        long montantTotal = 0;

        // Vérifier toutes les mises et calculer le montant total.
        for (Bet mise : mises) {

            if (mise == null) {
                throw new IllegalArgumentException(
                        "Une mise ne peut pas être nulle."
                );
            }

            montantTotal = Math.addExact(
                    montantTotal,
                    mise.getMontant()
            );
        }

        // Retirer toutes les mises du portefeuille.
        portefeuille.retirer(montantTotal);

        // Faire tourner la roulette une seule fois.
        int numero = roulette.spin();

        RouletteCouleur couleur = roulette.getCouleur(numero);

        List<ResultatPartie> resultats = new ArrayList<>();

        long gainTotal = 0;

        // Évaluer chaque mise avec le même résultat.
        for (Bet mise : mises) {

            boolean miseGagnante =
                    evaluateur.estGagnante(mise, numero);

            long gain =
                    evaluateur.calculerGain(mise, numero);

            gainTotal = Math.addExact(gainTotal, gain);

            resultats.add(
                    new ResultatPartie(
                            numero,
                            couleur,
                            miseGagnante,
                            gain,
                            mise.getMontant()
                    )
            );
        }

        // Verser tous les gains en une seule opération.
        if (gainTotal > 0) {
            portefeuille.deposer(gainTotal);
        }

        return List.copyOf(resultats);
    }
}
