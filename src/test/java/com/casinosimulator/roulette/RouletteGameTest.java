
package com.casinosimulator.roulette;

import com.casinosimulator.wallet.Wallet;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RouletteGameTest {

    // Roulette contrôlée pour éviter les résultats aléatoires.
    private static class RouletteControlee extends RouletteWheel {

        private final int resultat;
        private int nombreRotations = 0;

        RouletteControlee(int resultat) {
            this.resultat = resultat;
        }

        @Override
        public int spin() {
            nombreRotations++;
            return resultat;
        }

        public int getNombreRotations() {
            return nombreRotations;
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
        RouletteControlee roulette = new RouletteControlee(17);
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
        assertEquals(0, roulette.getNombreRotations());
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

    // TESTS DES MISES MULTIPLES

    @Test
    void plusieursMisesGagnantes() {
        Wallet portefeuille = new Wallet(1000);
        RouletteControlee roulette = new RouletteControlee(17);
        BetEvaluator evaluateur = new BetEvaluator();

        RouletteGame jeu = new RouletteGame(
                portefeuille, roulette, evaluateur
        );

        List<Bet> mises = List.of(
                new Bet(100, 17),
                new Bet(200, RouletteCouleur.NOIR)
        );

        List<ResultatPartie> resultats = jeu.jouerTour(mises);

        assertEquals(2, resultats.size());

        assertTrue(resultats.get(0).estMiseGagnante());
        assertEquals(3600, resultats.get(0).getGain());

        assertTrue(resultats.get(1).estMiseGagnante());
        assertEquals(400, resultats.get(1).getGain());

        assertEquals(4700, portefeuille.getSolde());
        assertEquals(1, roulette.getNombreRotations());
    }

    @Test
    void plusieursMisesPerdantes() {
        Wallet portefeuille = new Wallet(1000);
        RouletteControlee roulette = new RouletteControlee(17);
        BetEvaluator evaluateur = new BetEvaluator();

        RouletteGame jeu = new RouletteGame(
                portefeuille, roulette, evaluateur
        );

        List<Bet> mises = List.of(
                new Bet(100, 12),
                new Bet(200, RouletteCouleur.ROUGE),
                new Bet(50, Parite.PAIR)
        );

        List<ResultatPartie> resultats = jeu.jouerTour(mises);

        assertEquals(3, resultats.size());

        for (ResultatPartie resultat : resultats) {
            assertFalse(resultat.estMiseGagnante());
            assertEquals(0, resultat.getGain());
        }

        assertEquals(650, portefeuille.getSolde());
        assertEquals(1, roulette.getNombreRotations());
    }

    @Test
    void misesGagnantesEtPerdantes() {
        Wallet portefeuille = new Wallet(1000);
        RouletteControlee roulette = new RouletteControlee(17);
        BetEvaluator evaluateur = new BetEvaluator();

        RouletteGame jeu = new RouletteGame(
                portefeuille, roulette, evaluateur
        );

        List<Bet> mises = List.of(
                new Bet(100, 17),
                new Bet(200, RouletteCouleur.ROUGE),
                new Bet(50, Parite.IMPAIR)
        );

        List<ResultatPartie> resultats = jeu.jouerTour(mises);

        assertTrue(resultats.get(0).estMiseGagnante());
        assertFalse(resultats.get(1).estMiseGagnante());
        assertTrue(resultats.get(2).estMiseGagnante());

        assertEquals(3600, resultats.get(0).getGain());
        assertEquals(0, resultats.get(1).getGain());
        assertEquals(100, resultats.get(2).getGain());

        assertEquals(4350, portefeuille.getSolde());
        assertEquals(1, roulette.getNombreRotations());
    }

    @Test
    void soldeInsuffisantPourPlusieursMises() {
        Wallet portefeuille = new Wallet(300);
        RouletteControlee roulette = new RouletteControlee(17);
        BetEvaluator evaluateur = new BetEvaluator();

        RouletteGame jeu = new RouletteGame(
                portefeuille, roulette, evaluateur
        );

        List<Bet> mises = List.of(
                new Bet(200, 17),
                new Bet(200, RouletteCouleur.NOIR)
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> jeu.jouerTour(mises)
        );

        assertEquals(300, portefeuille.getSolde());
        assertEquals(0, roulette.getNombreRotations());
    }

    @Test
    void listeMisesVide() {
        Wallet portefeuille = new Wallet(1000);
        RouletteControlee roulette = new RouletteControlee(17);
        BetEvaluator evaluateur = new BetEvaluator();

        RouletteGame jeu = new RouletteGame(
                portefeuille, roulette, evaluateur
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> jeu.jouerTour(List.of())
        );

        assertEquals(1000, portefeuille.getSolde());
        assertEquals(0, roulette.getNombreRotations());
    }

    @Test
    void listeMisesNulle() {
        Wallet portefeuille = new Wallet(1000);
        RouletteControlee roulette = new RouletteControlee(17);
        BetEvaluator evaluateur = new BetEvaluator();

        RouletteGame jeu = new RouletteGame(
                portefeuille, roulette, evaluateur
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> jeu.jouerTour(null)
        );

        assertEquals(1000, portefeuille.getSolde());
        assertEquals(0, roulette.getNombreRotations());
    }

    @Test
    void miseNulleDansLaListe() {
        Wallet portefeuille = new Wallet(1000);
        RouletteControlee roulette = new RouletteControlee(17);
        BetEvaluator evaluateur = new BetEvaluator();

        RouletteGame jeu = new RouletteGame(
                portefeuille, roulette, evaluateur
        );

        List<Bet> mises = java.util.Arrays.asList(
                new Bet(100, 17),
                null
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> jeu.jouerTour(mises)
        );

        assertEquals(1000, portefeuille.getSolde());
        assertEquals(0, roulette.getNombreRotations());
    }

    @Test
    void paiementTotalDesMisesGagnantes() {
        Wallet portefeuille = new Wallet(1000);
        RouletteControlee roulette = new RouletteControlee(0);
        BetEvaluator evaluateur = new BetEvaluator();

        RouletteGame jeu = new RouletteGame(
                portefeuille, roulette, evaluateur
        );

        List<Bet> mises = List.of(
                new Bet(100, 0),
                new Bet(200, RouletteCouleur.NOIR),
                new Bet(50, Parite.PAIR)
        );

        List<ResultatPartie> resultats = jeu.jouerTour(mises);

        assertTrue(resultats.get(0).estMiseGagnante());
        assertFalse(resultats.get(1).estMiseGagnante());
        assertFalse(resultats.get(2).estMiseGagnante());

        assertEquals(3600, resultats.get(0).getGain());
        assertEquals(0, resultats.get(1).getGain());
        assertEquals(0, resultats.get(2).getGain());

        assertEquals(4250, portefeuille.getSolde());
        assertEquals(1, roulette.getNombreRotations());
    }
}
