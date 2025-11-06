package banking_system;

public class Loan {
    private Customer customer;
    private double amount;
    private int tenure; 
    private double interestRate;

    public Loan(Customer customer, double amount, int tenure, double interestRate) {
        this.customer = customer;
        this.amount = amount;
        this.tenure = tenure;
        this.interestRate = interestRate;
    }
}

