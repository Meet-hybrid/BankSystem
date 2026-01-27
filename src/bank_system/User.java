package bank_system;

import exceptions.BankSystemExceptions;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class User {

    private String name;
    private String bvn;
    private List<Account> accounts = new ArrayList<>();

    public User(String name) {
        this.name = name;
        this.bvn = generateBVN();
    }

    private String generateBVN() {
       return UUID.randomUUID()
                .toString()
                .replaceAll("[^0-9]", "")
                .substring(0, 11);
    }

    public void addAccount(Account account) {
        if (account == null) {
            throw new BankSystemExceptions("Account cannot be null");
        }
        if (accounts.contains(account)) {
            throw new BankSystemExceptions("Account already exists");
        }
        accounts.add(account);
    }
    public List<Account> getAccounts() {
        return accounts;
    }

    public String getBVN() {
        return bvn;
    }

    public String getName() {
        return name;
    }

}
