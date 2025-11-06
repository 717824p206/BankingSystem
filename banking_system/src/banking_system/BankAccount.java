package banking_system;

import java.util.ArrayList;

public abstract class BankAccount {
    protected String accountNumber;
    protected double balance;
    protected Customer customer;
    protected ArrayList<Transaction> transactions = new ArrayList<>();
    protected int pin; 

    public BankAccount(String accountNumber, Customer customer, double balance, int pin) {
        this.accountNumber = accountNumber;
        this.customer = customer;
        this.balance = balance;
        this.pin = pin;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public int getPin() {
        return pin;
    }
    public Customer getCustomer() {
        return customer;
    }


    public void setPin(int pin) {
        this.pin = pin;
    }

    public abstract void deposit(double amount);

    public abstract void withdraw(double amount);
}

