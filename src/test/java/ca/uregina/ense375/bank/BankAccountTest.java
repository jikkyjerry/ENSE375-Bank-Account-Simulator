package ca.uregina.ense375.bank;

import ca.uregina.ense375.model.BankAccount;
import ca.uregina.ense375.model.User;
import java.math.BigDecimal;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class BankAccountTest {

    private User owner = new User("testuser", "testpwd");

    //test that a bank account can be created with valid parameters
    @Test
    void testCreateBankAccount() {
        BankAccount account = new BankAccount("123456", new BigDecimal("100.00"), owner, "Test Account");
        Assertions.assertEquals("123456", account.getAccountNumber());
        Assertions.assertEquals(new BigDecimal("100.00"), account.getBalance());
        Assertions.assertEquals(owner, account.getOwner());
        Assertions.assertEquals("Test Account", account.getAccountName());
    }

    //test that a bank account cannot be created with a null account number
    @Test
    void nullAccountNumber() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new BankAccount(null, new BigDecimal("100.00"), owner, "Test Account");
        });
    }

    //test that a bank account cannot be created with a null balance
    @Test
    void nullBalance() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new BankAccount("123456", null, owner, "Test Account");
        });
    }

    //test that a bank account cannot be created with a null owner
    @Test
    void nullOwner() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new BankAccount("123456", new BigDecimal("100.00"), null, "Test Account");
        });
    }

    //test that the account name can be updated
    @Test
    void setAccountName_ValidName_UpdatesName() {
        BankAccount account = new BankAccount("1001", new BigDecimal("100"), owner, "Checking");

        account.setAccountName("Savings");

        Assertions.assertEquals("Savings", account.getAccountName());
    }

    //test that an empty account name is rejected
    @Test
    void emptyAccountName() {
        BankAccount account = new BankAccount("1001", new BigDecimal("100"), owner, "Checking");

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            account.setAccountName("");
        });
    }

    //test that a null account name is rejected when updating the account name
    @Test
    void nullAccountNameUpdate() {
        BankAccount account = new BankAccount("1223456", new BigDecimal("100"), owner, "Test Account");

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            account.setAccountName(null);
        });
    }

    //test that an empty account number is rejected
    @Test
    void emptyAccountNumber() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new BankAccount("", new BigDecimal("100.00"), owner, "Test Account");
        });
    }

    //test that a negative initial balance is rejected
    @Test
    void negativeInitialBalance() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new BankAccount("123456", new BigDecimal("-100.00"), owner, "Test Account");
        });
    }

    //test that a 0 initial balance is accepted
    @Test
    void zeroInitialBalance() {
        BankAccount account = new BankAccount("123456", new BigDecimal("0.00"), owner, "Test Account");
        Assertions.assertEquals(new BigDecimal("0.00"), account.getBalance());
    }

}