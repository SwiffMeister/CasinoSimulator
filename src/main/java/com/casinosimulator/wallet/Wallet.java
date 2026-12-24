package com.casinosimulator.wallet;

public class Wallet {

    private long balance;

    public Wallet(long balanceInitiale) {
        if (balanceInitiale < 0) {
            throw new IllegalArgumentException("La balance initiale ne peut pas être négative.");
        }

        this.balance = balanceInitiale;
    }

    public long getBalance() {
        return balance;
    }

    public void deposer(long montant) {
        if (montant <= 0) {
            throw new IllegalArgumentException("Le montant doit être plus grand que 0");
        }
        balance += montant;
    }

    public void retirer(long montant) {
        if (montant <= 0) {
            throw new IllegalArgumentException("Le montant doit être plus grand que 0");
        }
        if (montant > balance) {
            throw new IllegalArgumentException("Vous ne pouvez pas retirer plus que votre solde.");
        }
        balance -= montant;
    }
}
