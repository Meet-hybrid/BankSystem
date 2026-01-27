package bank_system;

import exceptions.BankSystemExceptions;

public class Bank {
    private String name;
    private String bankCode;


    public Bank(String name, String bankCode) {
        if (bankCode == null || bankCode.length() != 3) {
            throw new BankSystemExceptions("Bank code must have 3 characters");
        }
        this.name = name;
        this.bankCode = bankCode;
    }

    public String getName() {
        return name;
    }

    public String getBankCode() {
        return bankCode;
    }
}
