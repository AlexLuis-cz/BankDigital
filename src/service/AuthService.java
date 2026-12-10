package service;

import exceptions.ErrorCreatingAccountException;
import exceptions.UserAccountException;
import model.Account;
import model.Bank;
import repository.UserRepository;

public class AuthService implements UserRepository {
    private static final Bank BANK = new Bank();

    @Override
    public Account createAccount(String name, String email, String password) {
        if (BANK.getAccounts().isEmpty()) {
            Account account = new Account(name, email, password);
            BANK.addAccount(account);
            return account;
        }

        for (int i = 0; i < BANK.getAccounts().size(); i++) {
            if (BANK.getAccounts().get(i).getEmail().equals(email)) {
                throw new UserAccountException("An account with this email already exists.");
            }
        }

        verifyEmail(email);
        verifyPassword(password);

        Account account = new Account(name, email, password);
        BANK.addAccount(account);
        return account;
    }

    @Override
    public Account logIn(String email, String password) {
        if (BANK.getAccounts().isEmpty()) {
            throw new UserAccountException("Invalid email or password.");
        }

        for (Account account : BANK.getAccounts()) {
            if (account.getEmail().equals(email) && account.getPassword().equals(password)) {
                return account;
            }
        }

        throw new UserAccountException("Invalid email or password.");
    }

    private static void verifyEmail(String email) {
        String emailPattern = "([a-zA-Z0-9]+)@([a-z]{2,13}+)(\\.[a-z]+)+";

        if (email.matches(emailPattern)) {
            return;
        }
        throw new ErrorCreatingAccountException("Enter a valid email address.");
    }

    private static void verifyPassword(String password) {
        byte minimumPasswordLength = 8;

        if (password.length() < minimumPasswordLength) {
            throw new ErrorCreatingAccountException("The password must be at least 8 characters long.");
        }
    }

    public static Bank getBank() {
        return BANK;
    }
}
