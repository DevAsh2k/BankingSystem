package BankingSystem;

import java.util.*;

public class Bank {
    ArrayList<Account> accounts = new ArrayList<>();
    Random random = new Random();

    //Generate Account Number
    private int generateAccountNumber() {

        int accountNumber;
        boolean exists;

        do {

            accountNumber = random.nextInt(90000) + 10000;
            exists = false;

            for (Account account : accounts) {

                if (account.getAccountNumber() == accountNumber) {
                    exists = true;
                    break;
                }

            }

        } while (exists);

        return accountNumber;
    }

    //Create Account
    public void createAccount(String accountName) {
        Account account = new Account(generateAccountNumber(), accountName, 0);
        accounts.add(account);

        System.out.println("\nAccount created successfully!");

        account.displayInfo();
    }
    
    //View Account
    public void viewAccount() {
        System.out.println("\n========== VIEWING ACCOUNTS ==========");
        if(accounts.isEmpty()) {
            System.out.println("No account found.");
            return;
        }

        for (Account account : accounts) {
            account.displayInfo();
        }
    }
    
    //Search
    public Account searchAccountNumber(int accountNumber) {

        for (Account account : accounts) {
            
            if (account.getAccountNumber() == accountNumber) {
                return account;
            }
        }

        return null;

    }
    
    //Deposit
    public void deposit(int accountNumber, double amount) {

        try {

            Account account = searchAccountNumber(accountNumber);

            if (account == null) {
                System.out.println("Account Number Not Exist.");    
            }

            account.deposit(amount);
        } catch (NullPointerException e) {
      // TODO: handle exception
        }

    }
    
    //Withdraw
    public void withdraw(int accountNumber, double amount) {

        try {

            Account account = searchAccountNumber(accountNumber);

            if (account == null) {
                System.out.println("Account Number Not Exist.");    
            }

            account.withdraw(amount);
        } catch (NullPointerException e) {
      // TODO: handle exception
        }

    }

    //Trasfer amount
    public void transferAmount(int fromAccountNumber, int toAccountNumber, double amountToTransfer) {
        try {
            
            Account account1 = searchAccountNumber(fromAccountNumber);
            Account account2 = searchAccountNumber(toAccountNumber);

            if (account1 == null) {
                System.out.println("First Account Number Not Exist.");
            }

            if (account2 == null) {
                System.out.println("Second Account Number Not Exist.");
            }
            
            if (amountToTransfer > account1.getBalance()) {
                System.out.println("Insufficient balance.");
            } else {
                double deductAccount1 = account1.getBalance() - amountToTransfer;
                account1.setBalance(deductAccount1);

                double addAmountAccount2 = account2.getBalance() + amountToTransfer;
                account2.setBalance(addAmountAccount2);

                System.out.println("Transer Succesfully!");
            } 

        } catch (Exception e) {
            // TODO: handle exception
        }

    }

    //Delete Account
    public boolean deleteAcount(int accountNumber) {
        Account account = searchAccountNumber(accountNumber);

        if (account == null) {
            return false;
        }

        accounts.remove(account);
        return true;
    }

}