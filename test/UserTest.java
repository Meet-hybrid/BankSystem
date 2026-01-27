import bank_system.User;
import bank_system.Account;
import exceptions.BankSystemExceptions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class UserTest {


    @Test
    public void createUser_UserHasBVN_Test() {
        User user = new User("Hybrid");
        assertNotNull(user.getBVN());        assertEquals(11, user.getBVN().length());
        assertTrue(user.getBVN().matches("\\d{11}"));    }

    @Test
    public void createTwoUser_UserHasUniqueBVN_Test() {
        User user = new User("Hybrid");
        User user2 = new User("Leana");
        assertNotEquals(user2.getBVN(), user.getBVN());
    }

    @Test
    public void newUser_HasNoAccount_Test() {
        User user = new User("Hybrid");
        assertEquals(0, user.getAccounts().size());
    }

    @Test
    public void newUser_HasAccount_Test() {
        User user = new User("Hybrid");
        Account account = new Account();
        user.addAccount(account);
        assertEquals(1, user.getAccounts().size());
    }

    @Test
    public void newUser_HasAccount_WithBalance_Test() {
        User user = new User("Hybrid");
        Account account = new Account();
        user.addAccount(account);
        assertEquals(account.getBalance(), user.getAccounts().get(0).getBalance());
    }

    @Test
    public void userHasMultipleAccounts_Test() {
        User user = new User("Hybrid");
        user.addAccount(new Account());
        user.addAccount(new Account());
        assertEquals(2, user.getAccounts().size());
    }

    @Test
    public void addingSameAccountTwice_ThrowsException_Test() {
        User user = new User("Hybrid");
        Account account = new Account();
        user.addAccount(account);
        assertThrows(BankSystemExceptions.class, ()  -> user.addAccount(account));

    }

    @Test
    public void createUser_NameIsStoredCorrectly_Test() {
        User user = new User("Hybrid");
        assertEquals("Hybrid", user.getName());
    }

    @Test
    public void addingAccountToOneUser_DoesNotAffectAnotherUser_Test() {
        User user1 = new User("Hybrid");
        User user2  = new User("Leana");

        user1.addAccount(new Account());

        assertEquals(1, user1.getAccounts().size());
        assertEquals(0, user2.getAccounts().size());
    }

    @Test
    public void addingNullAccount_ThrowsException_Test() {
        User user = new User("Hybrid");
        assertThrows(BankSystemExceptions.class, ()  -> user.addAccount(null));
    }



}
