package com.wallet;

public class WalletApp {
    public static void main(String[] args) {
        Wallet user1 = new Wallet(1000);
        Wallet user2 = new Wallet(500);

        user1.deposit(200);
        user1.transfer(user2, 300);

        System.out.println("User1 Balance: " + user1.getBalance());
        System.out.println("User2 Balance: " + user2.getBalance());
    }
}