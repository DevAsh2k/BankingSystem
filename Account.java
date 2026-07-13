package BankingSystem;

public class Account {
    private int accountNumber;
    private String accountName;
    private double balance;

    Account(int accountNumber, String accountName, int balance) {
        this.accountNumber = accountNumber;
        this.accountName = accountName;
        this.balance = 0;
    }

    //Getters
    public int getAccountNumber() {
        return accountNumber;
    }

    public String getAccountName() {
        return accountName;
    }

    public double getBalance() {
        return balance;
    }
    
    //Setters
    public void setAccountHolder(String accountName) {
        this.accountName = accountName;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void displayInfo() {
        System.out.printf("""
                %n========== %s's Account ==========
                Account Number : %d
                Name           : %s
                Balance        : $%.2f%n
                """,accountName, accountNumber, accountName, balance);
    }

    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Withdrawal failed. Insufficient balance.");
            return;
        }

        balance -= amount;
        System.out.println("Successfully withdrew $" + amount);
        
    }
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit failed. Amount must be positive.");
            return;
        }
        
        balance += amount;
        System.out.println("Successfully deposited $" + amount);
    }
}