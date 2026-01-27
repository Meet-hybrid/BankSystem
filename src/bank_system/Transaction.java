package bank_system;

import java.time.LocalDateTime;

public class Transaction {
    private static int nextId = 1;
    private int id;
    private Account account;
    private String type; // "DEPOSIT" or "WITHDRAWAL"
    private int amount;
    private LocalDateTime dateTime;
    private String description;

    public Transaction(Account account, String type, int amount, String description) {
        this.id = nextId++;
        this.account = account;
        this.type = type;
        this.amount = amount;
        this.dateTime = LocalDateTime.now();
        this.description = description;
    }

    public int getId() {
        return id;
    }

    public Account getAccount() {
        return account;
    }

    public String getType() {
        return type;
    }

    public int getAmount() {
        return amount;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return String.format("Transaction{id=%d, type='%s', amount=%d, dateTime=%s, description='%s'}",
                id, type, amount, dateTime, description);
    }
}