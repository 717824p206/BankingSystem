package banking_system;

import java.time.LocalDateTime;

public abstract class Transaction {
    protected String transactionId;
    protected LocalDateTime dateTime;
    protected double amount;
    protected String type;

    public Transaction(String type, double amount) {
        this.transactionId = "TXN-" + System.currentTimeMillis();
        this.dateTime = LocalDateTime.now();
        this.amount = amount;
        this.type = type;
    }
}


