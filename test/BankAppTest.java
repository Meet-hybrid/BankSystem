import bank_system.Account;
import bank_system.BankApp;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BankAppTest {

    @Test
    public void testThatBankHasNoAccount(){
        BankApp bank = new BankApp();
        assertEquals(0, bank.getNumberOfAccounts());
    }

    @Test
    public void testBankHasAccount(){
        BankApp bank = new BankApp();
        int id = bank.createAccount("Hybrid");
        assertEquals(1, bank.getNumberOfAccounts());
        assertEquals(1, id);
    }

    @Test
    public void testBankHasMultipleAccounts(){
        BankApp bank = new BankApp();
        bank.createAccount("Hybrid");
        bank.createAccount("Leena");
        assertEquals(2, bank.getNumberOfAccounts());
    }

    @Test
    public void createAccount_ReturnsUniqueId_Test(){
        BankApp bank = new BankApp();
        int id1 = bank.createAccount("Hybrid");
        int id2 = bank.createAccount("Leena");
        assertNotEquals(id1, id2);
    }

    @Test
    public void createAccount_NameIsStoredCorrectly_Test(){
        BankApp bank = new BankApp();
        int id = bank.createAccount("Hybrid");

        Account account = bank.findAccountById(id);
        assertNotNull(account);
        assertEquals("Hybrid", account.getName());
    }

    @Test
    public void findInvalidAccountById_ReturnsNull_Test(){
        BankApp bank = new BankApp();
        assertNull(bank.findAccountById(100));
    }

    @Test
    public void multipleAccounts_Created_MatchesCount_Test(){
        BankApp bank = new BankApp();
        bank.createAccount("Hybrid");
        bank.createAccount("Leena");
        bank.createAccount("Hybrid2");

        assertEquals(3, bank.getNumberOfAccounts());
    }
}

