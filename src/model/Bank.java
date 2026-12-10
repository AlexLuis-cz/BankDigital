package model;

import engine.BankEngine;
import util.InputUtil;

import java.util.ArrayList;
import java.util.Scanner;

public class Bank {
    private static final ArrayList<Account> ACCOUNTS = new ArrayList<>();
    private static final BankEngine BANK_ENGINE = new BankEngine();

    public Bank() {

    }

    public ArrayList<Account> getAccounts() {
        return ACCOUNTS;
    }

    public static void validateLogin(Account account) {
        Scanner scanner = new Scanner(System.in);
        String password = scanner.nextLine();

        if (password.equals(account.getPassword())) {
            System.out.println(account);
        } else {
            System.out.println("Login failed. Would you like to try again?");
            byte option = InputUtil.readByte();
            switch (option) {
                case 1:
                    validateLogin(account);
                    break;
                case 2:
                    BANK_ENGINE.showBankingMenu(account);
            }
        }
    }

    public void addAccount(Account account) {
        ACCOUNTS.add(account);
    }
}
