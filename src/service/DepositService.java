package service;

import model.Account;
import util.InputUtil;

public class DepositService {
    public void deposit(Account account) {
        double amount = InputUtil.readDouble("Deposit amount: ");

        if (amount <= 0) {
            System.out.println("Invalid deposit amount.");
            deposit(account);
        }

        System.out.printf("Deposited amount: %.2f%n", amount);
        account.increaseBalance(amount);
        account.recordDeposit(amount);
    }
}
