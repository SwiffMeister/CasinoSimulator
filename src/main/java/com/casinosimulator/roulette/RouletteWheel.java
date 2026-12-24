package com.casinosimulator.roulette;

import java.util.Random;

public class RouletteWheel {
    private Random random = new Random();

    public RouletteWheel() {}

    public int spin() {
        return random.nextInt(37);
    }
}
