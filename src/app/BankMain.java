package app;

import engine.BankEngine;

public class BankMain {
    public static void main(String[] args) {
        BankEngine bankEngine = new BankEngine();
        bankEngine.showAuthenticationMenu();
    }
}
