package Task1;

import java.util.*;

public class BankingSystem {

    public static void main(String[] args) {

        System.out.println("=== Banking System Started ===");

        ArrayList<Account> accounts = new ArrayList<>();

        Account acc1 = new Account();
        SavingsAccount acc2 = new SavingsAccount();

        accounts.add(acc1);
        accounts.add(acc2);

        System.out.println("Accounts created successfully");

        // Deposit
        acc1.deposit(1000);
        System.out.println("Deposited 1000 into Account 1");

        acc2.deposit(2000);
        System.out.println("Deposited 2000 into Savings Account");

        // Withdraw
        try {
            acc1.withdraw(500);
            System.out.println("Withdrawn 500 from Account 1");
        } catch (InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Interest calculation
        acc2.calculateInterest();
        System.out.println("Interest calculated for Savings Account");

        // Final balance
        System.out.println("Account 1 Balance: " + acc1.balance);
        System.out.println("Savings Account Balance: " + acc2.balance);

        System.out.println("=== Banking System Finished ===");
    }
}