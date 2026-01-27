import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import bank_system.*;

public class TransactionTest {

    @Test
    public void transaction_Created_WithCorrectDetails_Test() {
        Bank bank = new Bank("Test Bank", "001");
        Account account = new Account(1, "Test User", bank);
        Transaction transaction = new Transaction(account, "DEPOSIT", 1000, "Test deposit");

        assertNotNull(transaction);
        assertEquals(account, transaction.getAccount());
        assertEquals("DEPOSIT", transaction.getType());
        assertEquals(1000, transaction.getAmount());
        assertEquals("Test deposit", transaction.getDescription());
        assertNotNull(transaction.getDateTime());
    }

    @Test
    public void transaction_ToString_Works_Test() {
        Bank bank = new Bank("Test Bank", "001");
        Account account = new Account(1, "Test User", bank);
        Transaction transaction = new Transaction(account, "WITHDRAWAL", 500, "Test withdrawal");

        String toString = transaction.toString();
        assertTrue(toString.contains("WITHDRAWAL"));
        assertTrue(toString.contains("500"));
        assertTrue(toString.contains("Test withdrawal"));
    }
}