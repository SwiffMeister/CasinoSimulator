package com.casinosimulator.roulette;

import java.util.Random;

public class RouletteWheel {
    private final Random random = new Random();

    public RouletteWheel() {}

    public int spin() {
        return random.nextInt(37);
    }

    public RouletteCouleur getCouleur(int nombre) {
        if (nombre < 0 || nombre >= 37) {
            throw new IllegalArgumentException("Le nombre doit être entre 0 et 36.");
        }

        return switch(nombre) {
            case 0 -> RouletteCouleur.VERT;

            case 1, 3, 5, 7, 9, 12, 14, 16, 18, 19, 21, 23, 25, 27, 30, 32, 34, 36 -> RouletteCouleur.ROUGE;

            default -> RouletteCouleur.NOIR;
        };
    }
}
