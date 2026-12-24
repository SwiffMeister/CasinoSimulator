package com.casinosimulator.roulette;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class RouletteWheelTest {
    @Test
    void spinRetourneNombreValide() {
        RouletteWheel a = new RouletteWheel();
        int nombre = a.spin();

        assertTrue(nombre >= 0 && nombre < 37);
    }

    @Test
    void cas0() {
        assertEquals(RouletteCouleur.VERT, new RouletteWheel().getCouleur(0));
    }

    @Test
    void cas1() {
        assertEquals(RouletteCouleur.ROUGE, new RouletteWheel().getCouleur(1));
    }

    @Test
    void cas2() {
        assertEquals(RouletteCouleur.NOIR, new RouletteWheel().getCouleur(2));
    }

    @Test
    void cas35() {
        assertEquals(RouletteCouleur.NOIR, new RouletteWheel().getCouleur(35));
    }

    @Test
    void cas36() {
        assertEquals(RouletteCouleur.ROUGE, new RouletteWheel().getCouleur(36));
    }

    @Test
    void cas37() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> new RouletteWheel().getCouleur(37));

        assertEquals("Le nombre doit être entre 0 et 36.", exception.getMessage());
    }

    @Test
    void casNegatif() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> new RouletteWheel().getCouleur(-1));

        assertEquals("Le nombre doit être entre 0 et 36.", exception.getMessage());
    }
}
