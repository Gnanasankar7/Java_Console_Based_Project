package Project;

import java.util.*;
import java.util.ArrayList;

public class Wallet {
    private double balance;
    private double spendingLimit;
    private ArrayList<Transaction> history;

    public Wallet() {
        this.balance = 0;
        this.spendingLimit = 500; 
        this.history = new ArrayList<>();
    }
    public void addMoney(double amount)
    {
        balance += amount;
        history.add(new Transaction("Deposit", amount));
    }
    public boolean payMoney(double amount) 
    {
        if (amount > balance)
        {
            System.out.println("Insufficient Balance");
            return false;
        }
        if (amount > spendingLimit)
        {
            System.out.println("Spending Limit Reached");
            return false;
        }
        balance -= amount;
        history.add(new Transaction("Payment", amount));

        if (amount >= 50)
        {
            double cashback = amount * 0.10;
            balance += cashback;
            history.add(new Transaction("Cashback:", cashback));
            System.out.println("Cashback" + cashback + " applied");
        }
        return true;
    }
    public double getBalance()
    { 
    	return balance; 
    	}  
    public void setSpendingLimit(double limit) 
    { 
    	this.spendingLimit = limit;
    	}   
    public double getSpendingLimit()
    {
    	return spendingLimit;
    	}
    public void printHistory()
    {
        if (history.isEmpty()) 
        {
            System.out.println("No Transactions");
        } 
        else
        {
            history.forEach(System.out::println);
        }
    }
}