package service;

import model.Account;
import model.Payments;
import util.InputUtil;

public class WithdrawalService implements Payments {

    @Override
    public void withdraw(Account account) {
        double amount = InputUtil.readDouble("Withdrawal amount: ");

        // Reject zero or negative amounts.
        if (amount <= 0) {
            System.out.println("Invalid amount.");
            withdraw(account);
        }

        if (amount <= account.getBalance()) {
            account.setBalance(account.getBalance() - amount);
            System.out.println("Withdrawal completed.");
            System.out.printf("Withdrawn by: %s%n", account.getName());
            System.out.printf("Withdrawn amount: %.2f", amount);
            System.out.printf("%nRemaining balance: %.2f%n", account.getBalance());
        } else {
            System.out.println("Insufficient funds.");
        }
    }
}
