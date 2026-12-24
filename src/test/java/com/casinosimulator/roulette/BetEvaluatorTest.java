package com.casinosimulator.roulette;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BetEvaluatorTest {

    private final BetEvaluator evaluateur = new BetEvaluator();

    // ==========================================
    // MISES SUR UN NUMÉRO
    // ==========================================

    @Test
    void numeroGagnant() {
        Bet mise = new Bet(100, 17);

        assertTrue(evaluateur.estGagnante(mise, 17));
        assertEquals(3600, evaluateur.calculerGain(mise, 17));
    }

    @Test
    void numeroPerdant() {
        Bet mise = new Bet(100, 17);

        assertFalse(evaluateur.estGagnante(mise, 20));
        assertEquals(0, evaluateur.calculerGain(mise, 20));
    }

    @Test
    void numeroZeroGagnant() {
        Bet mise = new Bet(100, 0);

        assertTrue(evaluateur.estGagnante(mise, 0));
        assertEquals(3600, evaluateur.calculerGain(mise, 0));
    }

    // ==========================================
    // MISES SUR UNE COULEUR
    // ==========================================

    @Test
    void rougeGagnant() {
        Bet mise = new Bet(100, RouletteCouleur.ROUGE);

        assertTrue(evaluateur.estGagnante(mise, 19));
        assertEquals(200, evaluateur.calculerGain(mise, 19));
    }

    @Test
    void noirGagnant() {
        Bet mise = new Bet(100, RouletteCouleur.NOIR);

        assertTrue(evaluateur.estGagnante(mise, 2));
        assertEquals(200, evaluateur.calculerGain(mise, 2));
    }

    @Test
    void couleurPerdante() {
        Bet mise = new Bet(100, RouletteCouleur.ROUGE);

        assertFalse(evaluateur.estGagnante(mise, 2));
        assertEquals(0, evaluateur.calculerGain(mise, 2));
    }

    @Test
    void couleurPerdanteSurZero() {
        Bet mise = new Bet(100, RouletteCouleur.ROUGE);

        assertFalse(evaluateur.estGagnante(mise, 0));
        assertEquals(0, evaluateur.calculerGain(mise, 0));
    }

    // ==========================================
    // MISES SUR LA PARITÉ
    // ==========================================

    @Test
    void pairGagnant() {
        Bet mise = new Bet(100, Parite.PAIR);

        assertTrue(evaluateur.estGagnante(mise, 18));
        assertEquals(200, evaluateur.calculerGain(mise, 18));
    }

    @Test
    void impairGagnant() {
        Bet mise = new Bet(100, Parite.IMPAIR);

        assertTrue(evaluateur.estGagnante(mise, 19));
        assertEquals(200, evaluateur.calculerGain(mise, 19));
    }

    @Test
    void paritePerdante() {
        Bet mise = new Bet(100, Parite.PAIR);

        assertFalse(evaluateur.estGagnante(mise, 19));
        assertEquals(0, evaluateur.calculerGain(mise, 19));
    }

    @Test
    void paritePerdanteSurZero() {
        Bet mise = new Bet(100, Parite.PAIR);

        assertFalse(evaluateur.estGagnante(mise, 0));
        assertEquals(0, evaluateur.calculerGain(mise, 0));
    }

    // ==========================================
    // VALIDATION DES PARAMÈTRES
    // ==========================================

    @Test
    void miseNulle() {
        assertThrows(
                IllegalArgumentException.class,
                () -> evaluateur.estGagnante(null, 17)
        );
    }

    @Test
    void resultatNegatif() {
        Bet mise = new Bet(100, 17);

        assertThrows(
                IllegalArgumentException.class,
                () -> evaluateur.estGagnante(mise, -1)
        );
    }

    @Test
    void resultatSuperieurA36() {
        Bet mise = new Bet(100, 17);

        assertThrows(
                IllegalArgumentException.class,
                () -> evaluateur.estGagnante(mise, 37)
        );
    }
}
