import bank_system.Bank;
import exceptions.BankSystemExceptions;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BankTest {

    @Test
    public void createBank_HasName_Test()
    {
        Bank bank = new Bank("First Bank", "011");
        assertEquals("First Bank", bank.getName());
    }

    @Test
    public void createBank_HasBankCode_Test() {
        Bank bank = new Bank("GTBank", "058");
        assertEquals("058", bank.getBankCode());
    }

    @Test
    public void bankCodeMustBeThreeDigits_Test() {
        assertThrows(BankSystemExceptions.class, () -> new Bank("Test Bank", "01")  );

    }
}
