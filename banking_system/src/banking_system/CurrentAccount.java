package banking_system;

public class CurrentAccount extends BankAccount {
    public CurrentAccount(String accountNumber, Customer customer, double balance, int pin) {
        super(accountNumber, customer, balance, pin);
    }

    @Override
    public void deposit(double amount) {
        balance += amount;
        transactions.add(new DepositTransaction(amount));
        System.out.println(" Deposit Successful! New Balance: ₹" + balance);
    }

    @Override
    public void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            transactions.add(new WithdrawalTransaction(amount));
            System.out.println(" Withdrawal Successful! New Balance: ₹" + balance);
        } else {
            System.out.println(" Insufficient funds!");
        }
    }
}



