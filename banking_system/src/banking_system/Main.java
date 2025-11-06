package banking_system;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankService bankService = new BankService();
        int choice;

        System.out.println(" Welcome to SimpleBank Management System");

        do {
            System.out.println("\n=================================");
            System.out.println("1. Add Customer");
            System.out.println("2. Open Account");
            System.out.println("3. Deposit Money");
            System.out.println("4. Withdraw Money");
            System.out.println("5. Apply Loan");
            System.out.println("6. Display Account Details");
            System.out.println("7. List All Customers");
            
            System.out.println("8. Exit");
            System.out.println("9. View Transaction History");
            System.out.println("=================================");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Address: ");
                    String address = sc.nextLine();
                    System.out.print("Enter Phone: ");
                    String phone = sc.nextLine();
                    bankService.addCustomer(name, address, phone);
                }
                case 2 -> {
                    System.out.print("Enter Customer ID: ");
                    String cid = sc.nextLine();
                    Customer c = bankService.findCustomerById(cid);
                    if (c == null) {
                        System.out.println("❌ Customer not found!");
                        break;
                    }
                    System.out.print("Enter Account Type (Savings/Current): ");
                    String type = sc.nextLine();
                    System.out.print("Enter Initial Deposit: ");
                    double amount = sc.nextDouble();
                    bankService.openAccount(c, type, amount);
                }
                case 3 -> {
                    System.out.print("Enter Account Number: ");
                    String acc = sc.nextLine();
                    System.out.print("Enter Amount to Deposit: ");
                    double amt = sc.nextDouble();
                    bankService.deposit(acc, amt);
                }
                case 4 -> {
                    System.out.print("Enter Account Number: ");
                    String acc = sc.nextLine();
                    System.out.print("Enter Amount to Withdraw: ");
                    double amt = sc.nextDouble();
                    bankService.withdraw(acc, amt);
                }
                case 5 -> {
                    System.out.print("Enter Customer ID: ");
                    String cid = sc.nextLine();
                    System.out.print("Enter Account Number: ");
                    String acc = sc.nextLine();
                    bankService.applyLoan(cid, acc);
                }
                case 6 -> {
                    System.out.print("Enter Account Number: ");
                    String acc = sc.nextLine();
                    bankService.displayAccountDetails(acc);
                }
                case 7 -> bankService.listAllCustomers();
                case 8 -> System.out.println(" Exiting... Thank you for using SimpleBank!");
                case 9 -> {
                    System.out.print("Enter Account Number: ");
                    String acc = sc.nextLine();
                    bankService.viewTransactionHistory(acc);
                }
                default -> System.out.println("⚠Invalid choice! Try again.");
            }
        } while (choice != 8);

        sc.close();
    }
}
