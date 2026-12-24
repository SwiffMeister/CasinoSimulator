package com.casinosimulator.roulette;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BetTest {

    @Test
    void creationMiseNumero() {
        Bet mise = new Bet(100, 17);

        assertEquals(100, mise.getMontant());
        assertEquals(BetType.NUMERO, mise.getType());
        assertEquals(17, mise.getChoixNumero());
        assertNull(mise.getChoixCouleur());
        assertNull(mise.getChoixParite());
    }

    @Test
    void creationMiseCouleur() {
        Bet mise = new Bet(250, RouletteCouleur.ROUGE);

        assertEquals(250, mise.getMontant());
        assertEquals(BetType.ROUGE_NOIR, mise.getType());
        assertEquals(RouletteCouleur.ROUGE, mise.getChoixCouleur());
        assertNull(mise.getChoixParite());
    }

    @Test
    void creationMiseParite() {
        Bet mise = new Bet(500, Parite.PAIR);

        assertEquals(500, mise.getMontant());
        assertEquals(BetType.PAIR_IMPAIR, mise.getType());
        assertEquals(Parite.PAIR, mise.getChoixParite());
    }

    @Test
    void creationMiseMontantZero() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Bet(0, 17)
        );
    }

    @Test
    void creationMiseMontantNegatif() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Bet(-100, 17)
        );
    }

    @Test
    void creationMiseNumeroInvalide() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Bet(100, 37)
        );
    }

    @Test
    void creationMiseCouleurVerte() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Bet(100, RouletteCouleur.VERT)
        );
    }

    @Test
    void creationMiseCouleurNulle() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Bet(100, (RouletteCouleur) null)
        );
    }

    @Test
    void creationMisePariteNulle() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Bet(100, (Parite) null)
        );
    }
}
