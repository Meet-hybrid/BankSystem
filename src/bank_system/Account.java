package bank_system;

import exceptions.BankSystemExceptions;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.UUID;

public class Account {
    int balance;
    private  int id;
    private  String name;
    private Bank bank;
    private String Nuban;
    private String bvn;
    List<Transaction> transactions = new ArrayList<>();

    public Account() {
        this.balance = 0;
    }

    public  Account(int id, String name, Bank bank) {
        if (bank == null) {
            throw new BankSystemExceptions("Account must belong to Bank");
        }
        this.balance = 0;
        this.id = id;
        this.name = name;
        this.bank = bank;
        this.Nuban = generateNuban();
        this.bvn = generateBVN();
    }

    private String generateNuban() {
        String bankCode = bank.getBankCode();
        String serial = String.format("%06d", id);
        String base = bankCode + serial;

        int[] weights = {3,7,3,3,7,3,3,7,3};
        int sum = 0;

        for (int nub = 0; nub < 9; nub++) {
            sum += Character.getNumericValue(base.charAt(nub)) * weights[nub];
        }
        int checkDigit = (10 - (sum % 10)) % 10;
        return base + checkDigit;
    }

    private String generateBVN() {
        Random random = new Random();
        StringBuilder bvn = new StringBuilder();
        for (int i = 0; i < 11; i++) {
            bvn.append(random.nextInt(10));
        }
        return bvn.toString();
    }

    public String getNuban() {
        return Nuban;
    }

    public String getBvn() {
        return bvn;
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

    public Bank getBank() {
        return bank;
    }

    public void deposit(int amount) {
        if (amount <= 0) throw new BankSystemExceptions("Amount must be greater than zero");
        balance = balance + amount;
        transactions.add(new Transaction(this, "DEPOSIT", amount, "Deposit transaction"));

    }

    public void withdraw(int amount) {
        if (amount <= 0) {throw new BankSystemExceptions("Amount must be greater than zero");
        }
        if  (amount > balance) {
            throw new BankSystemExceptions("Insufficient balance");

        }
        balance = balance - amount;
        transactions.add(new Transaction(this, "WITHDRAWAL", amount, "Withdrawal transaction"));
    }

    public void transfer(Account recipient, int amount) {
        if (amount <= 0) {
            throw new BankSystemExceptions("Transfer amount must be greater than zero");
        }
        if (amount > balance) {
            throw new BankSystemExceptions("Insufficient balance for transfer");
        }
        if (recipient == null) {
            throw new BankSystemExceptions("Recipient account cannot be null");
        }
        if (this == recipient) {
            throw new BankSystemExceptions("Cannot transfer to the same account");
        }

        this.balance -= amount;
        recipient.balance += amount;

        transactions.add(new Transaction(this, "TRANSFER_OUT", amount, "Transfer to " + recipient.getNuban()));
        recipient.transactions.add(new Transaction(recipient, "TRANSFER_IN", amount, "Transfer from " + this.getNuban()));
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public static boolean isValidNuban(String nuban) {
        if (nuban == null || !nuban.matches("\\d{10}")) return false;

        int sum = 0;
        int[] weights = {3,7,3,3,7,3,3,7,3};

        for (int nub = 0; nub < 9; nub++) {
            sum += Character.getNumericValue(nuban.charAt(nub)) * weights[nub];
        }

        int checkDigit = (10 - (sum % 10)) % 10;
        int lastDigit = Character.getNumericValue(nuban.charAt(9));
        return (checkDigit == lastDigit);
    }
}
