package com.casinosimulator;

import com.casinosimulator.wallet.Wallet;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class WalletTest {

    @Test
    void creation1000Credits() {
        Wallet a = new Wallet(1000);

        assertEquals(1000, a.getBalance());
    }

    @Test
    void ajout500Credits() {
        Wallet a = new Wallet(1000);

        a.deposer(500);

        assertEquals(1500, a.getBalance());
    }

    @Test
    void retrait300Credits() {
        Wallet a = new Wallet(1000);

        a.retirer(300);

        assertEquals(700, a.getBalance());
    }

    @Test
    void creationSoldeNegatif() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            new Wallet(-100);
        });

        assertEquals("La balance initiale ne peut pas être négative.", exception.getMessage());
    }

    @Test
    void depotZero() {
        Wallet a = new Wallet(1000);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            a.deposer(0);
        });

        assertEquals("Le montant doit être plus grand que 0", exception.getMessage());
    }

    @Test
    void depotNegatif() {
        Wallet a = new Wallet(1000);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            a.deposer(-100);
        });

        assertEquals("Le montant doit être plus grand que 0", exception.getMessage());
    }

    @Test
    void retraitZero() {
        Wallet a = new Wallet(1000);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            a.retirer(0);
        });

        assertEquals("Le montant doit être plus grand que 0", exception.getMessage());
    }

    @Test
    void retraitSuperieurAuSolde() {
        Wallet a = new Wallet(1000);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            a.retirer(1001);
        });

        assertEquals("Vous ne pouvez pas retirer plus que votre solde.", exception.getMessage());
    }
}