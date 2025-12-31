package bank_system;
import java.util.ArrayList;
import java.util.List;

public class BankApp {

    private final List<Account>  accounts = new ArrayList<>();
    private int currentID = 0;

    public int getNumberOfAccounts() {
        return accounts.size();
    }

    public int createAccount(String name) {
        currentID++;
        Account account = new Account(currentID, name);
        accounts.add(account);
        return currentID;
    }

    public Account findAccountById(int id) {
        for (Account account : accounts) {
            if (account.getId() == id)  {
                return account;
            }
        }
        return null;
    }

    public int getCurrentID() {
        return currentID;
    }

    public void setCurrentID(int currentID) {
        this.currentID = currentID;
    }
}