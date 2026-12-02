package ca.uregina.ense375.bank;

import java.math.BigDecimal;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import ca.uregina.ense375.bank.model.BankAccount;
import ca.uregina.ense375.bank.model.Transaction;
import ca.uregina.ense375.bank.model.TransactionType;

class BankAccountTest {

    private BankAccount account;

    @BeforeEach
    void setUp() {
        account = new BankAccount(
            "0001", new BigDecimal("500.00")
        );
    }

    // ==================== CONSTRUCTOR TESTS ====================

    @Test
    void testValidAccountCreation() {
        assertEquals("0001", account.getAccountNumber());
        assertEquals(new BigDecimal("500.00"), account.getBalance());
        assertTrue(account.getTransactionHistory().isEmpty());
    }

    @Test
    void testNullAccountNumber() {
        assertThrows(IllegalArgumentException.class, () ->
            new BankAccount(null, new BigDecimal("100.00"))
        );
    }

    @Test
    void testEmptyAccountNumber() {
        assertThrows(IllegalArgumentException.class, () ->
            new BankAccount("", new BigDecimal("100.00"))
        );
    }

    @Test
    void testBlankAccountNumber() {
        assertThrows(IllegalArgumentException.class, () ->
            new BankAccount("   ", new BigDecimal("100.00"))
        );
    }

    @Test
    void testAccountNumberWithSpaces() {
        BankAccount newAccount = new BankAccount(
            "  0002  ", new BigDecimal("100.00")
        );

        assertEquals("0002", newAccount.getAccountNumber());
    }

    @Test
    void testNullInitialBalance() {
        assertThrows(IllegalArgumentException.class, () ->
            new BankAccount("0002", null)
        );
    }

    @Test
    void testNegativeInitialBalance() {
        assertThrows(IllegalArgumentException.class, () ->
            new BankAccount("0002", new BigDecimal("-0.01"))
        );
    }

    @Test
    void testZeroInitialBalance() {
        BankAccount emptyAccount = new BankAccount(
            "0002", BigDecimal.ZERO
        );

        assertEquals(
            new BigDecimal("0.00"),
            emptyAccount.getBalance()
        );
    }

    @Test
    void testFractionalCentInitialBalance() {
        assertThrows(IllegalArgumentException.class, () ->
            new BankAccount("0002", new BigDecimal("100.001"))
        );
    }

    @Test
    void testBalanceNormalization() {
        BankAccount newAccount = new BankAccount(
            "0002", new BigDecimal("100.000")
        );

        assertEquals(
            new BigDecimal("100.00"),
            newAccount.getBalance()
        );
    }

    // ==================== CREDIT TESTS ====================

    @Test
    void testValidCredit() {
        account.credit(new BigDecimal("100.00"));

        assertEquals(
            new BigDecimal("600.00"),
            account.getBalance()
        );
    }

    @Test
    void testZeroCredit() {
        assertThrows(IllegalArgumentException.class, () ->
            account.credit(BigDecimal.ZERO)
        );

        assertEquals(
            new BigDecimal("500.00"),
            account.getBalance()
        );
    }

    @Test
    void testNegativeCredit() {
        assertThrows(IllegalArgumentException.class, () ->
            account.credit(new BigDecimal("-100.00"))
        );

        assertEquals(
            new BigDecimal("500.00"),
            account.getBalance()
        );
    }

    @Test
    void testNullCredit() {
        assertThrows(IllegalArgumentException.class, () ->
            account.credit(null)
        );

        assertEquals(
            new BigDecimal("500.00"),
            account.getBalance()
        );
    }

    @Test
    void testFractionalCentCredit() {
        assertThrows(IllegalArgumentException.class, () ->
            account.credit(new BigDecimal("10.001"))
        );

        assertEquals(
            new BigDecimal("500.00"),
            account.getBalance()
        );
    }

    // ==================== DEBIT TESTS ====================

    @Test
    void testValidDebit() {
        account.debit(new BigDecimal("100.00"));

        assertEquals(
            new BigDecimal("400.00"),
            account.getBalance()
        );
    }

    @Test
    void testDebitEntireBalance() {
        account.debit(new BigDecimal("500.00"));

        assertEquals(
            new BigDecimal("0.00"),
            account.getBalance()
        );
    }

    @Test
    void testDebitExceedingBalance() {
        assertThrows(IllegalArgumentException.class, () ->
            account.debit(new BigDecimal("500.01"))
        );

        assertEquals(
            new BigDecimal("500.00"),
            account.getBalance()
        );
    }

    @Test
    void testZeroDebit() {
        assertThrows(IllegalArgumentException.class, () ->
            account.debit(BigDecimal.ZERO)
        );

        assertEquals(
            new BigDecimal("500.00"),
            account.getBalance()
        );
    }

    @Test
    void testNegativeDebit() {
        assertThrows(IllegalArgumentException.class, () ->
            account.debit(new BigDecimal("-100.00"))
        );

        assertEquals(
            new BigDecimal("500.00"),
            account.getBalance()
        );
    }

    @Test
    void testNullDebit() {
        assertThrows(IllegalArgumentException.class, () ->
            account.debit(null)
        );

        assertEquals(
            new BigDecimal("500.00"),
            account.getBalance()
        );
    }

    @Test
    void testFractionalCentDebit() {
        assertThrows(IllegalArgumentException.class, () ->
            account.debit(new BigDecimal("10.001"))
        );

        assertEquals(
            new BigDecimal("500.00"),
            account.getBalance()
        );
    }

    // ==================== TRANSACTION HISTORY TESTS ====================

    @Test
    void testAddTransaction() {
        Transaction transaction = new Transaction(
            TransactionType.DEPOSIT,
            new BigDecimal("100.00"),
            null,
            "0001"
        );

        account.addTransaction(transaction);

        assertEquals(1, account.getTransactionHistory().size());

        assertEquals(
            transaction,
            account.getTransactionHistory().get(0)
        );
    }

    @Test
    void testNullTransaction() {
        assertThrows(IllegalArgumentException.class, () ->
            account.addTransaction(null)
        );

        assertTrue(account.getTransactionHistory().isEmpty());
    }

    @Test
    void testTransactionHistoryCannotBeModifiedExternally() {
        Transaction transaction = new Transaction(
            TransactionType.DEPOSIT,
            new BigDecimal("100.00"),
            null,
            "0001"
        );

        account.addTransaction(transaction);

        assertThrows(UnsupportedOperationException.class, () ->
            account.getTransactionHistory().clear()
        );

        assertEquals(1, account.getTransactionHistory().size());
    }

    // ==================== MONETARY ACCURACY TEST ====================

    @Test
    void testDecimalPrecision() {
        BankAccount emptyAccount = new BankAccount(
            "0002", BigDecimal.ZERO
        );

        emptyAccount.credit(new BigDecimal("0.10"));
        emptyAccount.credit(new BigDecimal("0.20"));

        assertEquals(
            new BigDecimal("0.30"),
            emptyAccount.getBalance()
        );
    }
}