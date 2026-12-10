package model;

import java.util.ArrayList;

public class Account {
    protected String email;
    protected String name;
    protected String password;
    protected double balance;
    protected String transferKey;
    protected AccountType accountType;
    protected ArrayList<Double> depositHistory = new ArrayList<>();
    private CheckingAccount checkingAccount;

    public Account(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
    }

    public Account(String email, String password) {
        this.email = email;
        this.password = password;
    }

    public Account(Account source) {
        this.email = source.email;
        this.name = source.name;
        this.password = source.password;
        this.balance = source.balance;
        this.transferKey = source.transferKey;
        this.accountType = source.accountType;
        this.depositHistory = source.depositHistory;
        this.checkingAccount = source.checkingAccount;
    }

    public Account() {

    }

    // Setters
    public void setPassword(String password) {
        this.password = password;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setTransferKey(String transferKey) {
        this.transferKey = transferKey;
    }


    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void increaseBalance(double amount) {
        this.balance += amount;
    }

    public void setCheckingAccount(CheckingAccount checkingAccount) {
        this.checkingAccount = checkingAccount;
    }

    public void setCheckingOverdraftLimit(double overdraftLimit) {
        checkingAccount.setOverdraftLimit(overdraftLimit);
    }

    // Getters
    public String getEmail() {
        return this.email;
    }

    public double getBalance() {
        return this.balance;
    }

    public String getPassword() {
        return this.password;
    }

    public String getTransferKey() {
        return transferKey;
    }

    public double getCheckingOverdraftLimit() {
        return checkingAccount.getOverdraftLimit();
    }

    public String getName() {
        return this.name;
    }

    public CheckingAccount getCheckingAccount() {
        return this.checkingAccount;
    }

    // Statement
    public void recordDeposit(double amount) {
        depositHistory.add(amount);
    }

    public void printStatement() {
        for (Double amount : depositHistory) {
            System.out.println("Deposit amount: " + amount);
        }
    }


    @Override
    public String toString() {
        return "Account details\n" +
                "Email: " + this.email + '\n' +
                "Password: " + this.password + '\n';
    }
}
