import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import bank_system.*;
import exceptions.BankSystemExceptions;

public class NIBBSTest {

    @Test
    public void intraBankTransfer_NoFee_Test() {
        Bank bank = new Bank("Test Bank", "001");
        Account sender = new Account(1, "Sender", bank);
        Account recipient = new Account(2, "Recipient", bank);

        sender.deposit(1000); // Give sender money

        NIBBS.transfer(sender, recipient, 500);

        assertEquals(500, sender.getBalance());
        assertEquals(500, recipient.getBalance());

        // Check transactions
        assertEquals(2, sender.getTransactions().size()); // deposit + transfer
        assertEquals(1, recipient.getTransactions().size()); // only transfer
        assertEquals("TRANSFER_OUT", sender.getTransactions().get(1).getType());
        assertEquals("TRANSFER_IN", recipient.getTransactions().get(0).getType());
    }

    @Test
    public void interBankTransfer_WithFee_Test() {
        Bank bank1 = new Bank("Bank A", "001");
        Bank bank2 = new Bank("Bank B", "002");
        Account sender = new Account(1, "Sender", bank1);
        Account recipient = new Account(2, "Recipient", bank2);

        sender.deposit(1000); // Give sender money

        NIBBS.transfer(sender, recipient, 500);

        assertEquals(450, sender.getBalance()); // 500 + 50 fee
        assertEquals(500, recipient.getBalance());

        // Check transactions
        assertEquals(2, sender.getTransactions().size()); // deposit + NIBBS transfer
        assertEquals(1, recipient.getTransactions().size()); // only NIBBS transfer
        assertEquals("NIBBS_TRANSFER_OUT", sender.getTransactions().get(1).getType());
        assertEquals("NIBBS_TRANSFER_IN", recipient.getTransactions().get(0).getType());
        assertTrue(sender.getTransactions().get(1).getDescription().contains("Inter-bank transfer"));
    }

    @Test
    public void interBankTransfer_InsufficientFunds_Test() {
        Bank bank1 = new Bank("Bank A", "001");
        Bank bank2 = new Bank("Bank B", "002");
        Account sender = new Account(1, "Sender", bank1);
        Account recipient = new Account(2, "Recipient", bank2);

        sender.deposit(500); // Less than needed for 500 transfer + 50 fee

        assertThrows(BankSystemExceptions.class, () -> {
            NIBBS.transfer(sender, recipient, 500);
        });
    }

    @Test
    public void transferToSameAccount_ThrowsException_Test() {
        Bank bank = new Bank("Test Bank", "001");
        Account account = new Account(1, "User", bank);
        account.deposit(1000);

        assertThrows(BankSystemExceptions.class, () -> {
            NIBBS.transfer(account, account, 500);
        });
    }
}