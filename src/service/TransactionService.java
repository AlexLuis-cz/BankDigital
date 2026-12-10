package service;

import engine.BankEngine;
import model.Account;
import model.Bank;
import model.Payments;
import util.InputUtil;

public class TransactionService implements Payments {
    private static final BankEngine BANK_ENGINE = new BankEngine();

    public void createTransferKey(Account account) {
        InputUtil.consumeLineRemainder();

        System.out.println("New transfer key:");
        String newKey = InputUtil.readString();
        account.setTransferKey(newKey);

        BANK_ENGINE.showBankingMenu(account);
    }

    @Override
    public void transfer(Account account) {
        Bank bank = AuthService.getBank();

        System.out.print("Recipient Pix key: ");
        String recipientKey = InputUtil.readString();

        for (Account recipient : bank.getAccounts()) {
            if (bank.getAccounts().isEmpty()) return;

            if (recipientKey.equals(recipient.getTransferKey())) {
                double amount = InputUtil.readDouble("Transfer amount: ");

                // Reject zero or negative amounts.
                if (amount <= 0) {
                    System.out.println("Invalid amount.");
                    transfer(account);
                }

                if (account.getBalance() >= amount || account.getCheckingOverdraftLimit() >= amount) {
                    account.setBalance(account.getBalance() - amount);
                    recipient.setBalance(recipient.getBalance() + amount);
                    BANK_ENGINE.showBankingMenu(account);
                }
            }
        }
        System.out.println("Recipient not found.");
        BANK_ENGINE.showBankingMenu(account);
    }
}
