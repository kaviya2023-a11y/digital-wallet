package com.wallet;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class WalletTest {

    @Test
    void testDeposit() {
        Wallet wallet = new Wallet(1000);
        wallet.deposit(500);
        assertEquals(1500, wallet.getBalance());
    }

    @Test
    void testWithdraw() {
        Wallet wallet = new Wallet(1000);
        wallet.withdraw(400);
        assertEquals(600, wallet.getBalance());
    }

    @Test
    void testInsufficientBalance() {
        Wallet wallet = new Wallet(500);
        assertFalse(wallet.withdraw(1000));
    }

    @Test
    void testTransfer() {
        Wallet sender = new Wallet(1000);
        Wallet receiver = new Wallet(500);

        sender.transfer(receiver, 300);

        assertEquals(700, sender.getBalance());
        assertEquals(800, receiver.getBalance());
    }
}