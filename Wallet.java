package Project;

import java.util.ArrayList;

public class Wallet {
    private double balance;
    private double spendingLimit;
    private ArrayList<Transaction> history;

    public Wallet() {
        balance = 0;
        spendingLimit = 5000; 
        history = new ArrayList<>();
    }

    public void addMoney(double amount) {
        balance += amount;
        history.add(new Transaction("Added", amount));
        System.out.println("Money added successfully.");
    }

    public void payMoney(double amount) {
        if (amount > spendingLimit) {
            System.out.println("Payment exceeds spending limit!");
        } else if (amount > balance) {
            System.out.println("Insufficient balance!");
        } else {
            balance -= amount;
            double cashback = amount * 0.02;
            balance += cashback;

            history.add(new Transaction("Paid", amount));
            history.add(new Transaction("Cashback", cashback));

            System.out.println("Payment successful. Cashback " + cashback);
        }
    }

    public void checkBalance() {
        System.out.println("Current Balance: " + balance);
    }

    public void setSpendingLimit(double limit) {
        spendingLimit = limit;
        System.out.println("Spending limit updated.");
    }

    public void showHistory() {
        if (history.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }
        System.out.println("Transaction History:");
        for (Transaction t : history) {
            System.out.println(t.getDetails());
        }
    }

    public void summary() {
        System.out.println(" Wallet Summary ");
        System.out.println("Balance: " + balance);
        System.out.println("Spending Limit: " + spendingLimit);
        System.out.println("Total Transactions: " + history.size());
    }
}
