package com.casinosimulator.roulette;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class RouletteWheelTest {
    @Test
    void spinRetourneNombreValide() {
        RouletteWheel a = new RouletteWheel();
        int nombre = a.spin();

        assertTrue(nombre >= 0 && nombre < 37);
    }
}
