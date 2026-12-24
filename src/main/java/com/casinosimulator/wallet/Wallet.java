package com.casinosimulator.wallet;

public class Wallet {

    private long solde;

    public Wallet(long soldeInitiale) {
        if (soldeInitiale < 0) {
            throw new IllegalArgumentException("Le solde initial ne peut pas être négatif.");
        }

        this.solde = soldeInitiale;
    }

    public long getSolde() {
        return solde;
    }

    public void deposer(long montant) {
        if (montant <= 0) {
            throw new IllegalArgumentException("Le montant doit être supérieur à 0");
        }
        solde += montant;
    }

    public void retirer(long montant) {
        if (montant <= 0) {
            throw new IllegalArgumentException("Le montant doit être supérieur à 0");
        }
        if (montant > solde) {
            throw new IllegalArgumentException("Vous ne pouvez pas retirer plus que votre solde.");
        }
        solde -= montant;
    }
}
