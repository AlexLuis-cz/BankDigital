package model;

public class CheckingAccount extends Account {
    private double overdraftLimit;

    public CheckingAccount(Account account) {
        super(account);
    }

    
    public void setOverdraftLimit(double overdraftLimit) {
        this.overdraftLimit = overdraftLimit;
    }

    // Getters
    public double getOverdraftLimit() {
        return this.overdraftLimit;
    }
}
