import bank_system.Account;
import exceptions.BankSystemExceptions;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class AccountTest {

    @Test
    public void testIfAccountBalanceIsZero() {
        Account account = new Account();
        assertEquals(0,account.getBalance());
    }

    @Test
    public void deposit500_Balance500Test() {
        Account account = new Account();
        account.deposit(500);
        assertEquals(500,account.getBalance());
    }

    @Test
    public void deposit500_withdraw500_Balance0Test() {
        Account account = new Account();
        account.deposit(500);
        assertEquals(500,account.getBalance());

        account.withdraw(500);
        assertEquals(0,account.getBalance());
    }

    @Test
    public void deposit500_balanceIs500_Withdraw1000Test_throwsException() {
        Account account = new Account();
        account.deposit(500);
        assertEquals(500,account.getBalance());
        assertThrows(BankSystemExceptions.class, () -> account.withdraw(1000));
    }

    @Test
    public void deposit500_Withdraw300_balance200Test() {
        Account account = new Account();
        account.deposit(500);
        assertEquals(500,account.getBalance());
        account.withdraw(300);
        assertEquals(200,account.getBalance());

    }

    @Test
    public void deposit500_toBalance1000Test(){
        Account account = new Account();
        account.deposit(500);
        assertEquals(500,account.getBalance());
        account.deposit(500);
        assertEquals(1000,account.getBalance());
    }
}
