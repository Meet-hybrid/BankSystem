import bank_system.Account;
import bank_system.Bank;
import exceptions.BankSystemExceptions;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AccountBankTest {

    @Test
    public void accountHasBank_Test() {
        Bank bank = new Bank("First Bank", "011");
        Account account = new Account(1, "Hybrid", bank);
        assertEquals(bank, account.getBank());
    }

    @Test
    public void creatingAccountWithoutBank_ThrowsException_Test() {
        assertThrows(BankSystemExceptions.class, () -> new Account(1, "Hybrid", null));
    }
}
