package service;

import model.Bank;
import model.Account;

public class AccountListService {
    public static void printAccounts(Bank bank) {
        System.out.println("-------------- Registered Accounts --------------");
        for (Account account : bank.getAccounts()) {
            if (account == null) return;
            System.out.println("Name: " + account.getName());
        }
    }
}
