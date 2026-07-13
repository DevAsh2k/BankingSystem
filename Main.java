package BankingSystem;

import java.io.*;
import java.util.*;

public class Main {
    
    static BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
    static Bank bank = new Bank();
    static Random random = new Random();

    public static void main(String[] args) throws IOException{

        boolean isRunning = true;

        do {
            showMenu();
            int choice = readInt("Choose : ");

            switch (choice) {
                case 1 -> createAccount();
                case 2 -> bank.viewAccount();
                case 3 -> deposit();
                case 4 -> withdraw();
                case 5 -> transferMoney();
                case 6 -> searchAccount();
                case 7 -> deleteAcount();
                case 8 -> {System.out.println("Goodbye!");
                           isRunning = false;}
                default -> System.out.println("Invalid Input!");
            }
        } while (isRunning);

        input.close();

    }

    public static void showMenu() throws IOException{
        System.out.println("""
                \n========== BANKING SYSTEM ==========
                1. Create Account
                2. View Accounts
                3. Deposit
                4. Withdraw
                5. Transfer Money
                6. Search Account
                7. Delete Account
                8. Exit
                """);
    }
    
    //1
    private static void createAccount() throws IOException{
        System.out.println("\n========== CREATING ACCOUNT ==========");

        bank.createAccount(readString("Enter Account Holder : "));
    }
    
    //3
    private static void deposit() throws IOException{
        System.out.println("\n========== DEPOSITING AMOUNT ==========");

        bank.deposit(readInt("Enter Account Number: "), readDouble("Enter Amount : $"));
    }

    //4
    private static void withdraw() throws IOException{
        System.out.println("\n========== WITHDRAWING AMOUNT ==========");

        bank.withdraw(readInt("Enter Account Number: "), readDouble("Enter Amount : $"));
    }
    
    //5
    private static void searchAccount() throws IOException{
        System.out.println("\n========== SEARCHING ACCOUNT ==========");

        int accNum_Input = readInt("Enter Account Number : ");

        Account account = bank.searchAccountNumber(accNum_Input);

        if (account == null){
            System.out.println("Account not found.");
            return;
        }

        account.displayInfo();
    }
    
    //6
    private static void transferMoney() throws IOException{
        System.out.println("\n========== TRANSFER MONEY ==========");

        bank.transferAmount(readInt("Enter sender account number   : "), 
                            readInt("Enter recipient account number: "), 
                            readDouble("Enter amount to transfer      : $"));
    }
    
    //7
    private static void deleteAcount() throws IOException{
        System.out.println("\n========== DELETE ACCOUNT ==========");

        int number = readInt("Enter Account Number : ");

        System.out.println(bank.deleteAcount(number) ? "Account deleted successfully." : "Account not found.");

    }

    //Input method
    private static int readInt(String message) throws IOException {
        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(input.readLine().trim());
            } catch (NumberFormatException e) {
               System.out.println("Invalid Input!");
            }
        }
    }

    private static double readDouble(String message) throws IOException {
        while (true) {
            try {
                System.out.print(message);
                return Double.parseDouble(input.readLine().trim());
            } catch (NumberFormatException e) {
               System.out.println("Invalid Input!");
            }
        }
    }

    private static String readString(String message) throws IOException{
        System.out.print(message);
        return input.readLine().trim();
    }

}