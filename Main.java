package Project;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Wallet wallet = new Wallet();
        int choice;

        do {
            System.out.println("\n--- Digital Wallet Simulator ---");
            System.out.println("1. Add Money");
            System.out.println("2. Pay Money");
            System.out.println("3. Check Balance");
            System.out.println("4. Transaction History");
            System.out.println("5. Set Spending Limit");
            System.out.println("6. Summary");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter amount: ");
                    wallet.addMoney(sc.nextDouble());
                    break;

                case 2:
                    System.out.print("Enter payment amount: ");
                    wallet.payMoney(sc.nextDouble());
                    break;

                case 3:
                    wallet.checkBalance();
                    break;

                case 4:
                    wallet.showHistory();
                    break;

                case 5:
                    System.out.print("Enter new spending limit: ");
                    wallet.setSpendingLimit(sc.nextDouble());
                    break;

                case 6:
                    wallet.summary();
                    break;

                case 0:
                    System.out.println("Thank you for using Digital Wallet!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 0);

        sc.close();
    }
}
