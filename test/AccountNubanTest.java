import bank_system.Account;
import bank_system.Bank;
import bank_system.BankApp;
import exceptions.BankSystemExceptions;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AccountNubanTest {

    @Test
    public void newlyCreatedAccount_HasNuban_Test() {
        Bank bank = new Bank("Access Bank", "044");
        Account account = new Account(1, "Hybrid", bank);

        assertNotNull(account.getNuban());
    }

    @Test
    public void generateNuban_Is10Digits_Test() {
        Bank bank = new Bank("Access Bank", "044");
        Account account = new Account(1, "Hybrid", bank);

        assertEquals(10, account.getNuban().length());
    }

    @Test
    public void sameSerialDifferentBanks_ProduceDifferentNuban_Test() {
        Bank bank1 = new Bank("Access Bank", "044");
        Bank bank2 = new Bank("UBA", "033");

        Account account1 = new Account(1, "Hybrid", bank1);
        Account account2 = new Account(1, "Hybrid", bank2);
        assertNotEquals(account1.getNuban(), account2.getNuban());
    }

    @Test
    public void generateNuban_IsNumeric_Test() {
        Bank bank = new Bank("Access Bank", "044");
        Account account = new Account(1, "Hybrid", bank);

        assertTrue(account.getNuban().matches("\\d+"));
    }

    @Test
    public void generateNuban_StartsWithBankCode_Test() {
        Bank bank = new Bank("Access Bank", "044");
        Account account = new Account(1, "Hybrid", bank);

        assertTrue(account.getNuban().startsWith("044"));
    }

    @Test
    public void generateNuban_PassesCheckDigitValidation_Test() {
        Bank bank = new Bank("Access Bank", "044");
        Account account = new Account(1, "Hybrid", bank);

        String nuban = account.getNuban();
        assertTrue(Account.isValidNuban(nuban));
    }

    @Test
    public void differentAccountIds_ProduceDifferenceNubans_Test() {
        Bank bank = new Bank("Access Bank", "044");
        Account account1 = new Account(1, "Hybrid", bank);
        Account account2 = new Account(2, "Hybrid", bank);

        assertNotEquals(account1.getNuban(), account2.getNuban());
    }

    @Test
    public void searchByNuban_ReturnsCorrectAccount_Test() {
        Bank bank = new Bank("Access Bank", "044");
        BankApp app = new BankApp();
        app.createAccount("Hybrid", bank);

        Account original = app.findAccountById(1);
        String generatedNuban = original.getNuban();

        Account found = app.findAccountByNuban(generatedNuban);

        assertNotNull(found);
        assertEquals("Hybrid", found.getName());
    }
}