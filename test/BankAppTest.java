import bank_system.Account;
import bank_system.Bank;
import bank_system.BankApp;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BankAppTest {

    private Bank createTestBank() {
       return new Bank("Test Bank", "011");
    }

    @Test
    public void testThatBankHasNoAccount(){
        BankApp bankApp = new BankApp();
        assertEquals(0, bankApp.getNumberOfAccounts());
    }

    @Test
    public void testBankHasAccount(){
        BankApp bankApp = new BankApp();
        int id = bankApp.createAccount("Hybrid", createTestBank());
        assertEquals(1, bankApp.getNumberOfAccounts());
        assertEquals(1, id);
    }

    @Test
    public void testBankHasMultipleAccounts(){
        BankApp bankApp = new BankApp();
        bankApp.createAccount("Hybrid", createTestBank());
        bankApp.createAccount("Leena", createTestBank());
        assertEquals(2, bankApp.getNumberOfAccounts());
    }

    @Test
    public void createAccount_ReturnsUniqueId_Test(){
        BankApp bankApp = new BankApp();
        int id1 = bankApp.createAccount("Hybrid", createTestBank());
        int id2 = bankApp.createAccount("Leena", createTestBank());
        assertNotEquals(id1, id2);
    }

    @Test
    public void createAccount_NameIsStoredCorrectly_Test(){
        BankApp bankApp = new BankApp();
        int id = bankApp.createAccount("Hybrid", createTestBank());

        Account account = bankApp.findAccountById(id);
        assertNotNull(account);
        assertEquals("Hybrid", account.getName());
    }

    @Test
    public void findInvalidAccountById_ReturnsNull_Test(){
        BankApp bankApp = new BankApp();
        assertNull(bankApp.findAccountById(100));
    }

    @Test
    public void multipleAccounts_Created_MatchesCount_Test(){
        BankApp bankApp = new BankApp();
        bankApp.createAccount("Hybrid", createTestBank());
        bankApp.createAccount("Leena", createTestBank());
        bankApp.createAccount("Hybrid2", createTestBank());

        assertEquals(3, bankApp.getNumberOfAccounts());
    }

    @Test
    public void bankApp_CanRetrieveBankName_Test(){
        BankApp bankApp = new BankApp();

        assertEquals("Multi-Bank System", bankApp.getBankName());

    }

    @Test
    public void bankApp_CanGetTheManaged_BankName_Test(){
        BankApp bankApp = new BankApp();

        assertEquals("Multi-Bank System", bankApp.getBankName());
    }

    @Test
    public void bankApp_DefaultConstructor_Works_Test(){
        BankApp bankApp = new BankApp();
        assertNotNull(bankApp);
        assertEquals(0, bankApp.getNumberOfAccounts());
    }
}

