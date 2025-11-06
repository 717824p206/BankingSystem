package banking_system;

import java.util.*;

public class BankService {
    ArrayList<Customer> customers = new ArrayList<>();
    ArrayList<BankAccount> accounts = new ArrayList<>();
    ArrayList<Loan> loans = new ArrayList<>();

    
    public void addCustomer(String name, String address, String phone) {
        String id = "CID" + System.currentTimeMillis()+(customers.size() + 1);
        Customer c = new Customer(id, name, address, phone);
        customers.add(c);
        System.out.println(" Customer added successfully! Customer ID: " + id);
    }

    
    public Customer findCustomerById(String id) {
        for (Customer c : customers) {
            if (c.getCustomerId().equalsIgnoreCase(id)) return c;
        }
        return null;
    }

    
    public BankAccount findAccount(String accNumber) {
        for (BankAccount acc : accounts) {
            if (acc.getAccountNumber().equalsIgnoreCase(accNumber)) return acc;
        }
        return null;
    }

    public void openAccount(Customer customer, String type, double initialDeposit) {
        Scanner sc = new Scanner(System.in);
        int pin;

        while (true) {
            System.out.print("Set a 4-digit numeric PIN for your account: ");
            pin = sc.nextInt();

            if (pin >= 1000 && pin <= 9999) break;
            else System.out.println("Invalid PIN! Please enter a 4-digit number (1000–9999).");
        }

        String accNumber = "ACC" +System.currentTimeMillis()+ (accounts.size() + 1);
        BankAccount account;

        if (type.equalsIgnoreCase("Savings")) {
            account = new SavingsAccount(accNumber, customer, initialDeposit, pin);
        } else {
            account = new CurrentAccount(accNumber, customer, initialDeposit, pin);
        }

        accounts.add(account);
        System.out.println(" Account created successfully! Account No: " + accNumber);
    }


    private boolean verifyPin(BankAccount acc) {
        java.io.Console console = System.console();
        int enteredPin;

        if (console != null) {
       
            char[] pinArray = console.readPassword("Enter your 4-digit PIN: ");
            try {
                enteredPin = Integer.parseInt(new String(pinArray));
            } catch (NumberFormatException e) {
                System.out.println(" Invalid PIN format!");
                return false;
            }
        } else {
           
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter your 4-digit PIN : ");
            enteredPin = sc.nextInt();
        }

        if (enteredPin == acc.getPin()) {
            return true;
        } else {
            System.out.println(" Incorrect PIN!");
            return false;
        }
    }


  
    public void deposit(String accNumber, double amount) {
        BankAccount acc = findAccount(accNumber);
        if (acc == null) {
            System.out.println(" Account not found!");
            return;
        }
        if (!verifyPin(acc)) return;
        acc.deposit(amount);
        System.out.println("Deposit successful! New balance: " + acc.getBalance());
    }

  
    public void withdraw(String accNumber, double amount) {
        BankAccount acc = findAccount(accNumber);
        if (acc == null) {
            System.out.println("Account not found!");
            return;
        }
        if (!verifyPin(acc)) return;
        acc.withdraw(amount);
        System.out.println(" Withdrawal successful! New balance: " + acc.getBalance());
    }

  
    public void displayAccountDetails(String accNumber) {
        BankAccount acc = findAccount(accNumber);
        if (acc == null) {
            System.out.println("Account not found!");
            return;
        }
        if (!verifyPin(acc)) return;

        System.out.println("\nAccount Details:");
        System.out.println("Customer Name: " + acc.getCustomer().getName());
        System.out.println("Account Number: " + acc.getAccountNumber());
        System.out.println("Balance: " + acc.getBalance());
    }

  
    public void viewTransactionHistory(String accNumber) {
        BankAccount acc = findAccount(accNumber);
        if (acc == null) {
            System.out.println(" Account not found!");
            return;
        }
        if (!verifyPin(acc)) return;

        System.out.println("\nTransaction History for Account: " + acc.getAccountNumber());
        System.out.println("---------------------------------------------");
        if (acc.transactions.isEmpty()) {
            System.out.println("No transactions found for this account yet.");
            return;
        }
        for (Transaction txn : acc.transactions) {
            System.out.println("Transaction ID : " + txn.transactionId);
            System.out.println("Type           : " + txn.type);
            System.out.println("Date/Time      : " + txn.dateTime);
            System.out.println("Amount         : " + txn.amount);
            System.out.println("---------------------------------------------");
        }
    }

    
    public void applyLoan(String customerId, String accNumber) {
        Scanner sc = new Scanner(System.in);

        System.out.println("\nLoan Eligibility Criteria:");
        System.out.println("--------------------------------------");
        System.out.println("1️ Customer must have an active bank account.");
        System.out.println("2️ Monthly income should be at least 3 times the monthly EMI.");
        System.out.println("3️ Account balance should be at least 10% of requested loan amount.");
        System.out.println("4️ Maximum loan amount allowed is ₹10,00,000.");
        System.out.println("--------------------------------------");

        System.out.print("\nDo you want to continue with loan application? (yes/no): ");
        String choice = sc.nextLine();
        if (!choice.equalsIgnoreCase("yes")) {
            System.out.println(" Loan application cancelled by user.");
            return;
        }

        BankAccount acc = findAccount(accNumber);
        Customer customer = findCustomerById(customerId);

        if (acc == null || customer == null) {
            System.out.println(" Invalid account or customer ID!");
            return;
        }

        
        if (!verifyPin(acc)) return;

        
        System.out.print("Enter Loan Amount: ");
        double loanAmount = sc.nextDouble();
        System.out.print("Enter Tenure (in months): ");
        int tenure = sc.nextInt();
        System.out.print("Enter Annual Interest Rate (%): ");
        double interestRate = sc.nextDouble();
        System.out.print("Enter Monthly Income: ");
        double monthlyIncome = sc.nextDouble();

        System.out.println("\n Processing Loan Application...");

        
        double monthlyInterest = interestRate / 12 / 100;
        double emi = (loanAmount * monthlyInterest * Math.pow(1 + monthlyInterest, tenure)) /
                     (Math.pow(1 + monthlyInterest, tenure) - 1);

        
        if (loanAmount > 1000000) {
            System.out.println(" Loan Rejected: Requested amount exceeds ₹10,00,000 limit.");
            return;
        }

        if (acc.getBalance() < loanAmount * 0.10) {
            System.out.println(" Loan Rejected: Account balance is less than 10% of loan amount.");
            return;
        }

        if (monthlyIncome < (emi * 3)) {
            System.out.println(" Loan Rejected: Monthly income too low for requested EMI.");
            System.out.printf(" Required income ≥ ₹%.2f, but you entered ₹%.2f%n", emi * 3, monthlyIncome);
            return;
        }

        
        Loan loan = new Loan(customer, loanAmount, tenure, interestRate);
        System.out.println("Loan Approved!");
        System.out.printf("Loan Amount: ₹%.2f | Tenure: %d months | EMI: ₹%.2f%n",
                          loanAmount, tenure, emi);
    }
    public void listAllCustomers() {
        if (customers.isEmpty()) {
            System.out.println(" No customers found.");
            return;
        }

        System.out.println("\n===== Customer List =====");
        for (Customer c : customers) {
            System.out.println("Customer ID: " + c.getCustomerId() +
                               " | Name: " + c.getName() +
                               " | Contact: " + c.getPhone());
        }
        System.out.println("============================");
    }


}
