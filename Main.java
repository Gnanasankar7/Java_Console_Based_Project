package Project;

import java.util.Scanner;

public class Main 
{
    public static void main(String[] args) 
    {
        Wallet wallet = new Wallet();
        Scanner sc = new Scanner(System.in);
        
        while (true) 
        {
            System.out.println("\n DIGITAL WALLET ");
            System.out.println("1.Add Money");
            System.out.println("2.Pay Money");
            System.out.println("3.Check Balance");
            System.out.println("4.History");
            System.out.println("5.Set Limit");
            System.out.println("6.Summary");
            System.out.println("7.Exit");
            System.out.print("Enter Ur Choice: ");
            int choice = sc.nextInt();

            switch (choice) 
            {
                case 1 :
                {
                    System.out.print("Enter amount: ");
                    wallet.addMoney(sc.nextDouble());
                }
                case 2:
                {
                    System.out.print("Enter payment: ");
                    wallet.payMoney(sc.nextDouble());
                }
                case 3:
                {
                	System.out.printf("Balance: %.2f\n", wallet.getBalance());
                }
                case 4:
                {
                	wallet.printHistory();
                }
                case 5:
                {
                    System.out.print("Enter new limit: ");
                    wallet.setSpendingLimit(sc.nextDouble());
                }
                case 6:
                {
                    System.out.println("Current Balance: " + wallet.getBalance());
                    System.out.println("Limit: " + wallet.getSpendingLimit());
                }
                case 7:
                {
                	System.exit(0);
                }
                default :
                {
                	System.out.println("No Option Selected");
                }
            }
        }     
    }
}