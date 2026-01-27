package bank_system;
import java.util.ArrayList;
import java.util.List;

public class BankApp {

    private final List<Account>  accounts = new ArrayList<>();
    private int currentID = 0;

    public BankApp() {
    }

    public BankApp(Bank bank) {
        // For backward compatibility, do nothing
    }
    public int getNumberOfAccounts() {
        return accounts.size();
    }

    public int createAccount(String name, Bank bank) {
        currentID++;
        Account account = new Account(currentID, name, bank);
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

//    public int getCurrentID() {
//        return currentID;
//    }
//
//    public void setCurrentID(int currentID) {
//        this.currentID = currentID;
//    }

    public String getBankName() {
        return "Multi-Bank System"; // Since multiple banks
    }



    public Account findAccountByNuban(String nuban) {
        for (Account account : accounts) {
            if (account.getNuban().equals(nuban)) {
                return account;
            }
        }
        return null;
    }
}