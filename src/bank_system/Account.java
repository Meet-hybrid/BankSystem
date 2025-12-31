package bank_system;

import exceptions.BankSystemExceptions;

public class Account {
    private int balance;
    private  int id;
    private  String name;

    public Account() {
        this.balance = 0;
    }

    public  Account(int id, String name) {
        this.balance = 0;
        this.id = id;
        this.name = name;
    }
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getBalance() {
        return balance;
    }

    public void deposit(int amount) {
        if (amount <= 0) throw new BankSystemExceptions("Amount must be greater than zero");
        balance = balance + amount;

    }

    public void withdraw(int amount) {
        if  (amount > balance) {
            throw new BankSystemExceptions("Insufficient balance");

        }
        balance = balance - amount;
    }
}
