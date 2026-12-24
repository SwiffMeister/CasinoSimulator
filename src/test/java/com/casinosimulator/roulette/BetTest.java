package com.casinosimulator.roulette;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BetTest {

    @Test
    void creationMiseValide() {
        Bet mise = new Bet(100, BetType.NUMERO, 17, null);

        assertEquals(100, mise.getMontant());
        assertEquals(BetType.NUMERO, mise.getType());
        assertEquals(17, mise.getChoixNumero());
        assertNull(mise.getChoixCouleur());
    }

    @Test
    void creationMiseCouleur() {
        Bet mise = new Bet(250, BetType.ROUGE_NOIR, 0, RouletteCouleur.ROUGE);

        assertEquals(250, mise.getMontant());
        assertEquals(BetType.ROUGE_NOIR, mise.getType());
        assertEquals(RouletteCouleur.ROUGE, mise.getChoixCouleur());
    }

    @Test
    void creationMiseMontantZero() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Bet(0, BetType.NUMERO, 17, null)
        );

        assertEquals("Le montant doit être supérieur à 0.", exception.getMessage());
    }

    @Test
    void creationMiseMontantNegatif() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Bet(-100, BetType.NUMERO, 17, null)
        );
    }
}
