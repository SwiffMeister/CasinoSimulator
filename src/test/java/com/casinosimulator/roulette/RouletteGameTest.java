package com.casinosimulator.roulette;

import com.casinosimulator.wallet.Wallet;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RouletteGameTest {

    // Roulette contrôlée pour éviter les résultats aléatoires.
    private static class RouletteControlee extends RouletteWheel {

        private final int resultat;

        RouletteControlee(int resultat) {
            this.resultat = resultat;
        }

        @Override
        public int spin() {
            return resultat;
        }
    }

    @Test
    void miseGagnanteSurNumero() {
        Wallet portefeuille = new Wallet(1000);
        RouletteWheel roulette = new RouletteControlee(17);
        BetEvaluator evaluateur = new BetEvaluator();

        RouletteGame jeu = new RouletteGame(
                portefeuille, roulette, evaluateur
        );

        Bet mise = new Bet(100, 17);

        ResultatPartie resultat = jeu.jouer(mise);

        assertEquals(17, resultat.getNumero());
        assertEquals(RouletteCouleur.NOIR, resultat.getCouleur());
        assertTrue(resultat.estMiseGagnante());
        assertEquals(3600, resultat.getGain());
        assertEquals(100, resultat.getMontantMise());
        assertEquals(4500, portefeuille.getSolde());
    }

    @Test
    void misePerdanteSurNumero() {
        Wallet portefeuille = new Wallet(1000);
        RouletteWheel roulette = new RouletteControlee(12);
        BetEvaluator evaluateur = new BetEvaluator();

        RouletteGame jeu = new RouletteGame(
                portefeuille, roulette, evaluateur
        );

        Bet mise = new Bet(100, 17);

        ResultatPartie resultat = jeu.jouer(mise);

        assertEquals(12, resultat.getNumero());
        assertEquals(RouletteCouleur.ROUGE, resultat.getCouleur());
        assertFalse(resultat.estMiseGagnante());
        assertEquals(0, resultat.getGain());
        assertEquals(100, resultat.getMontantMise());
        assertEquals(900, portefeuille.getSolde());
    }

    @Test
    void soldeInsuffisant() {
        Wallet portefeuille = new Wallet(50);
        RouletteWheel roulette = new RouletteControlee(17);
        BetEvaluator evaluateur = new BetEvaluator();

        RouletteGame jeu = new RouletteGame(
                portefeuille, roulette, evaluateur
        );

        Bet mise = new Bet(100, 17);

        assertThrows(
                IllegalArgumentException.class,
                () -> jeu.jouer(mise)
        );

        assertEquals(50, portefeuille.getSolde());
    }

    @Test
    void miseNulle() {
        Wallet portefeuille = new Wallet(1000);
        RouletteWheel roulette = new RouletteControlee(17);
        BetEvaluator evaluateur = new BetEvaluator();

        RouletteGame jeu = new RouletteGame(
                portefeuille, roulette, evaluateur
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> jeu.jouer(null)
        );

        assertEquals(1000, portefeuille.getSolde());
    }

    @Test
    void portefeuilleNul() {
        RouletteWheel roulette = new RouletteControlee(17);
        BetEvaluator evaluateur = new BetEvaluator();

        assertThrows(
                IllegalArgumentException.class,
                () -> new RouletteGame(null, roulette, evaluateur)
        );
    }

    @Test
    void rouletteNulle() {
        Wallet portefeuille = new Wallet(1000);
        BetEvaluator evaluateur = new BetEvaluator();

        assertThrows(
                IllegalArgumentException.class,
                () -> new RouletteGame(portefeuille, null, evaluateur)
        );
    }

    @Test
    void evaluateurNul() {
        Wallet portefeuille = new Wallet(1000);
        RouletteWheel roulette = new RouletteControlee(17);

        assertThrows(
                IllegalArgumentException.class,
                () -> new RouletteGame(portefeuille, roulette, null)
        );
    }
}
