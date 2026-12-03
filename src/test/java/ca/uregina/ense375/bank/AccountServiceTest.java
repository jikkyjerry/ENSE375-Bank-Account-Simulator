package ca.uregina.ense375.bank;

import java.math.BigDecimal;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import ca.uregina.ense375.bank.model.BankAccount;
import ca.uregina.ense375.bank.model.User;
import ca.uregina.ense375.bank.service.AccountService;

class AccountServiceTest {

    private AccountService accountService;
    private User user1;
    private User user2;

    @BeforeEach
    void setUp() {
        accountService = new AccountService();

        user1 = new User("demo", "Pass123");
        user2 = new User("ethan", "Pass456");
    }

    // ==================== VALID ACCOUNT CREATION ====================

    @Test
    void testCreateValidAccount() {
        BankAccount account = accountService.createAccount(
            user1, "0001", new BigDecimal("500.00")
        );

        assertNotNull(account);
        assertEquals("0001", account.getAccountNumber());
        assertEquals(new BigDecimal("500.00"), account.getBalance());

        assertEquals(1, user1.getAccounts().size());
        assertSame(account, user1.getAccounts().get(0));
        assertTrue(account.getTransactionHistory().isEmpty());
    }

    @Test
    void testCreateAccountWithZeroBalance() {
        BankAccount account = accountService.createAccount(
            user1, "0001", BigDecimal.ZERO
        );

        assertEquals(
            new BigDecimal("0.00"), account.getBalance()
        );

        assertEquals(1, user1.getAccounts().size());
    }

    @Test
    void testCreateMultipleAccounts() {
        accountService.createAccount(
            user1, "0001", new BigDecimal("500.00")
        );

        accountService.createAccount(
            user1, "0002", new BigDecimal("200.00")
        );

        assertEquals(2, user1.getAccounts().size());
    }

    // ==================== DUPLICATE ACCOUNTS ====================

    @Test
    void testDuplicateAccountNumber() {
        accountService.createAccount(
            user1, "0001", new BigDecimal("500.00")
        );

        assertThrows(IllegalArgumentException.class, () ->
            accountService.createAccount(
                user1, "0001", new BigDecimal("200.00")
            )
        );

        assertEquals(1, user1.getAccounts().size());
    }

    @Test
    void testDuplicateAccountNumberWithSpaces() {
        accountService.createAccount(
            user1, "0001", new BigDecimal("500.00")
        );

        assertThrows(IllegalArgumentException.class, () ->
            accountService.createAccount(
                user1, "  0001  ", new BigDecimal("200.00")
            )
        );

        assertEquals(1, user1.getAccounts().size());
    }

    @Test
    void testSameAccountNumberForDifferentUsers() {
        BankAccount account1 = accountService.createAccount(
            user1, "0001", new BigDecimal("500.00")
        );

        BankAccount account2 = accountService.createAccount(
            user2, "0001", new BigDecimal("200.00")
        );

        assertNotSame(account1, account2);

        assertSame(
            account1, accountService.findAccount(user1, "0001")
        );

        assertSame(
            account2, accountService.findAccount(user2, "0001")
        );
    }

    // ==================== INVALID ACCOUNT CREATION ====================

    @Test
    void testCreateAccountWithNullUser() {
        assertThrows(IllegalArgumentException.class, () ->
            accountService.createAccount(
                null, "0001", new BigDecimal("500.00")
            )
        );
    }

    @Test
    void testCreateAccountWithNullNumber() {
        assertThrows(IllegalArgumentException.class, () ->
            accountService.createAccount(
                user1, null, new BigDecimal("500.00")
            )
        );

        assertTrue(user1.getAccounts().isEmpty());
    }

    @Test
    void testCreateAccountWithEmptyNumber() {
        assertThrows(IllegalArgumentException.class, () ->
            accountService.createAccount(
                user1, "", new BigDecimal("500.00")
            )
        );

        assertTrue(user1.getAccounts().isEmpty());
    }

    @Test
    void testCreateAccountWithBlankNumber() {
        assertThrows(IllegalArgumentException.class, () ->
            accountService.createAccount(
                user1, "   ", new BigDecimal("500.00")
            )
        );

        assertTrue(user1.getAccounts().isEmpty());
    }

    @Test
    void testCreateAccountWithNullBalance() {
        assertThrows(IllegalArgumentException.class, () ->
            accountService.createAccount(user1, "0001", null)
        );

        assertTrue(user1.getAccounts().isEmpty());
    }

    @Test
    void testCreateAccountWithNegativeBalance() {
        assertThrows(IllegalArgumentException.class, () ->
            accountService.createAccount(
                user1, "0001", new BigDecimal("-100.00")
            )
        );

        assertTrue(user1.getAccounts().isEmpty());
    }

    @Test
    void testCreateAccountWithFractionalCents() {
        assertThrows(IllegalArgumentException.class, () ->
            accountService.createAccount(
                user1, "0001", new BigDecimal("100.001")
            )
        );

        assertTrue(user1.getAccounts().isEmpty());
    }

    @Test
    void testInitialBalanceNormalization() {
        BankAccount account = accountService.createAccount(
            user1, "0001", new BigDecimal("100.000")
        );

        assertEquals(
            new BigDecimal("100.00"), account.getBalance()
        );
    }

    // ==================== ACCOUNT RETRIEVAL ====================

    @Test
    void testFindExistingAccount() {
        BankAccount account = accountService.createAccount(
            user1, "0001", new BigDecimal("500.00")
        );

        assertSame(
            account, accountService.findAccount(user1, "0001")
        );
    }

    @Test
    void testFindNonexistentAccount() {
        assertNull(accountService.findAccount(user1, "9999"));
    }

    @Test
    void testFindAnotherUsersAccount() {
        accountService.createAccount(
            user2, "0002", new BigDecimal("500.00")
        );

        assertNull(accountService.findAccount(user1, "0002"));
    }

    @Test
    void testFindAccountWithNullUser() {
        assertNull(accountService.findAccount(null, "0001"));
    }

    @Test
    void testFindAccountWithNullNumber() {
        assertNull(accountService.findAccount(user1, null));
    }

    @Test
    void testFindAccountWithBlankNumber() {
        assertNull(accountService.findAccount(user1, "   "));
    }

    @Test
    void testFindAccountNumberWithSpaces() {
        BankAccount account = accountService.createAccount(
            user1, "0001", new BigDecimal("500.00")
        );

        assertSame(
            account,
            accountService.findAccount(user1, "  0001  ")
        );
    }

    // ==================== ACCOUNT COLLECTION ====================

    @Test
    void testGetAllUserAccounts() {
        BankAccount account1 = accountService.createAccount(
            user1, "0001", new BigDecimal("500.00")
        );

        BankAccount account2 = accountService.createAccount(
            user1, "0002", new BigDecimal("200.00")
        );

        accountService.createAccount(
            user2, "0003", new BigDecimal("300.00")
        );

        List<BankAccount> accounts =
            accountService.getAccounts(user1);

        assertEquals(2, accounts.size());
        assertTrue(accounts.contains(account1));
        assertTrue(accounts.contains(account2));
    }

    @Test
    void testGetAccountsForUserWithNoAccounts() {
        assertTrue(
            accountService.getAccounts(user1).isEmpty()
        );
    }

    @Test
    void testGetAccountsWithNullUser() {
        assertThrows(IllegalArgumentException.class, () ->
            accountService.getAccounts(null)
        );
    }

    @Test
    void testAccountListCannotBeModifiedExternally() {
        accountService.createAccount(
            user1, "0001", new BigDecimal("500.00")
        );

        assertThrows(UnsupportedOperationException.class, () ->
            accountService.getAccounts(user1).clear()
        );

        assertEquals(
            1, accountService.getAccounts(user1).size()
        );
    }

    // ==================== DATA INTEGRITY ====================

    @Test
    void testFailedCreationPreservesExistingAccounts() {
        BankAccount existingAccount =
            accountService.createAccount(
                user1, "0001", new BigDecimal("500.00")
            );

        assertThrows(IllegalArgumentException.class, () ->
            accountService.createAccount(
                user1, "0002", new BigDecimal("-100.00")
            )
        );

        assertEquals(1, user1.getAccounts().size());
        assertSame(existingAccount, user1.getAccounts().get(0));

        assertEquals(
            new BigDecimal("500.00"),
            existingAccount.getBalance()
        );
    }
}