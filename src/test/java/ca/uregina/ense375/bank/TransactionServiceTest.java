package ca.uregina.ense375.bank;

import java.math.BigDecimal;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import ca.uregina.ense375.bank.model.BankAccount;
import ca.uregina.ense375.bank.model.Transaction;
import ca.uregina.ense375.bank.model.TransactionResult;
import ca.uregina.ense375.bank.model.TransactionType;

import ca.uregina.ense375.bank.service.TransactionService;
import ca.uregina.ense375.bank.service.TransactionValidator;

class TransactionServiceTest {

    private TransactionService service;
    private BankAccount source;
    private BankAccount destination;

    @BeforeEach
    void setUp() {

        TransactionValidator validator = new TransactionValidator();
        service = new TransactionService(validator);

        source = new BankAccount(
            "0001", new BigDecimal("500.00")
        );

        destination = new BankAccount(
            "0002", new BigDecimal("200.00")
        );
    }

    //DEPOSIT TESTS

@Test
void testSuccessfulDeposit() {

    TransactionResult result = service.deposit(
        source, new BigDecimal("100.00")
    );

    assertEquals(TransactionResult.SUCCESS, result);
    assertEquals(new BigDecimal("600.00"), source.getBalance());
    assertEquals(1, source.getTransactionHistory().size());

    Transaction transaction =
        source.getTransactionHistory().get(0);

    assertEquals(TransactionType.DEPOSIT, transaction.getType());
    assertEquals(new BigDecimal("100.00"), transaction.getAmount());
    assertNull(transaction.getSourceAccountNumber());
    assertEquals("0001", transaction.getDestinationAccountNumber());
}

@Test
void testMinimumDeposit() {

    TransactionResult result = service.deposit(
        source, new BigDecimal("0.01")
    );

    assertEquals(TransactionResult.SUCCESS, result);
    assertEquals(new BigDecimal("500.01"), source.getBalance());
    assertEquals(1, source.getTransactionHistory().size());
}

@Test
void testZeroDeposit() {

    TransactionResult result = service.deposit(
        source, BigDecimal.ZERO
    );

    assertEquals(TransactionResult.INVALID_AMOUNT, result);
    assertEquals(new BigDecimal("500.00"), source.getBalance());
    assertTrue(source.getTransactionHistory().isEmpty());
}

@Test
void testNegativeDeposit() {

    TransactionResult result = service.deposit(
        source, new BigDecimal("-100.00")
    );

    assertEquals(TransactionResult.INVALID_AMOUNT, result);
    assertEquals(new BigDecimal("500.00"), source.getBalance());
    assertTrue(source.getTransactionHistory().isEmpty());
}

@Test
void testDepositWithFractionalCents() {

    TransactionResult result = service.deposit(
        source, new BigDecimal("10.001")
    );

    assertEquals(TransactionResult.INVALID_AMOUNT, result);
    assertEquals(new BigDecimal("500.00"), source.getBalance());
    assertTrue(source.getTransactionHistory().isEmpty());
}

@Test
void testNullDepositAmount() {

    TransactionResult result = service.deposit(source, null);

    assertEquals(TransactionResult.INVALID_AMOUNT, result);
    assertEquals(new BigDecimal("500.00"), source.getBalance());
    assertTrue(source.getTransactionHistory().isEmpty());
}

@Test
void testDepositIntoNullAccount() {

    TransactionResult result = service.deposit(
        null, new BigDecimal("100.00")
    );

    assertEquals(TransactionResult.INVALID_ACCOUNT, result);
    assertEquals(new BigDecimal("500.00"), source.getBalance());
    assertTrue(source.getTransactionHistory().isEmpty());
}

// WITHDRAWAL TESTS 

@Test
void testSuccessfulWithdrawal() {

    TransactionResult result = service.withdraw(
        source, new BigDecimal("100.00")
    );

    assertEquals(TransactionResult.SUCCESS, result);
    assertEquals(new BigDecimal("400.00"), source.getBalance());
    assertEquals(1, source.getTransactionHistory().size());

    Transaction transaction =
        source.getTransactionHistory().get(0);

    assertEquals(TransactionType.WITHDRAWAL, transaction.getType());
    assertEquals(new BigDecimal("100.00"), transaction.getAmount());
    assertEquals("0001", transaction.getSourceAccountNumber());
    assertNull(transaction.getDestinationAccountNumber());
}

@Test
void testWithdrawalOfEntireBalance() {

    TransactionResult result = service.withdraw(
        source, new BigDecimal("500.00")
    );

    assertEquals(TransactionResult.SUCCESS, result);
    assertEquals(new BigDecimal("0.00"), source.getBalance());
    assertEquals(1, source.getTransactionHistory().size());
}

@Test
void testWithdrawalWithInsufficientFunds() {

    TransactionResult result = service.withdraw(
        source, new BigDecimal("500.01")
    );

    assertEquals(TransactionResult.INSUFFICIENT_FUNDS, result);
    assertEquals(new BigDecimal("500.00"), source.getBalance());
    assertTrue(source.getTransactionHistory().isEmpty());
}

@Test
void testZeroWithdrawal() {

    TransactionResult result = service.withdraw(
        source, BigDecimal.ZERO
    );

    assertEquals(TransactionResult.INVALID_AMOUNT, result);
    assertEquals(new BigDecimal("500.00"), source.getBalance());
    assertTrue(source.getTransactionHistory().isEmpty());
}

@Test
void testNegativeWithdrawal() {

    TransactionResult result = service.withdraw(
        source, new BigDecimal("-100.00")
    );

    assertEquals(TransactionResult.INVALID_AMOUNT, result);
    assertEquals(new BigDecimal("500.00"), source.getBalance());
    assertTrue(source.getTransactionHistory().isEmpty());
}

@Test
void testWithdrawalWithFractionalCents() {

    TransactionResult result = service.withdraw(
        source, new BigDecimal("10.001")
    );

    assertEquals(TransactionResult.INVALID_AMOUNT, result);
    assertEquals(new BigDecimal("500.00"), source.getBalance());
    assertTrue(source.getTransactionHistory().isEmpty());
}

@Test
void testNullWithdrawalAmount() {

    TransactionResult result = service.withdraw(source, null);

    assertEquals(TransactionResult.INVALID_AMOUNT, result);
    assertEquals(new BigDecimal("500.00"), source.getBalance());
    assertTrue(source.getTransactionHistory().isEmpty());
}

@Test
void testWithdrawalFromNullAccount() {

    TransactionResult result = service.withdraw(
        null, new BigDecimal("100.00")
    );

    assertEquals(TransactionResult.INVALID_ACCOUNT, result);
    assertEquals(new BigDecimal("500.00"), source.getBalance());
    assertTrue(source.getTransactionHistory().isEmpty());
}

// TRANSFER TESTS 

@Test
void testSuccessfulTransfer() {

    TransactionResult result = service.transfer(
        source, destination, new BigDecimal("100.00")
    );

    assertEquals(TransactionResult.SUCCESS, result);

    assertEquals(new BigDecimal("400.00"), source.getBalance());
    assertEquals(new BigDecimal("300.00"), destination.getBalance());

    assertEquals(1, source.getTransactionHistory().size());
    assertEquals(1, destination.getTransactionHistory().size());

    Transaction transaction =
        source.getTransactionHistory().get(0);

    assertEquals(TransactionType.TRANSFER, transaction.getType());
    assertEquals(new BigDecimal("100.00"), transaction.getAmount());
    assertEquals("0001", transaction.getSourceAccountNumber());
    assertEquals("0002", transaction.getDestinationAccountNumber());

    assertSame(
        transaction,
        destination.getTransactionHistory().get(0)
    );
}

@Test
void testTransferOfEntireBalance() {

    TransactionResult result = service.transfer(
        source, destination, new BigDecimal("500.00")
    );

    assertEquals(TransactionResult.SUCCESS, result);

    assertEquals(new BigDecimal("0.00"), source.getBalance());
    assertEquals(new BigDecimal("700.00"), destination.getBalance());

    assertEquals(1, source.getTransactionHistory().size());
    assertEquals(1, destination.getTransactionHistory().size());
}

@Test
void testTransferWithInsufficientFunds() {

    TransactionResult result = service.transfer(
        source, destination, new BigDecimal("500.01")
    );

    assertEquals(TransactionResult.INSUFFICIENT_FUNDS, result);
    assertAccountsUnchanged();
}

@Test
void testZeroTransfer() {

    TransactionResult result = service.transfer(
        source, destination, BigDecimal.ZERO
    );

    assertEquals(TransactionResult.INVALID_AMOUNT, result);
    assertAccountsUnchanged();
}

@Test
void testNegativeTransfer() {

    TransactionResult result = service.transfer(
        source, destination, new BigDecimal("-100.00")
    );

    assertEquals(TransactionResult.INVALID_AMOUNT, result);
    assertAccountsUnchanged();
}

@Test
void testTransferWithFractionalCents() {

    TransactionResult result = service.transfer(
        source, destination, new BigDecimal("10.001")
    );

    assertEquals(TransactionResult.INVALID_AMOUNT, result);
    assertAccountsUnchanged();
}

@Test
void testNullTransferAmount() {

    TransactionResult result = service.transfer(
        source, destination, null
    );

    assertEquals(TransactionResult.INVALID_AMOUNT, result);
    assertAccountsUnchanged();
}

@Test
void testTransferToSameAccount() {

    TransactionResult result = service.transfer(
        source, source, new BigDecimal("100.00")
    );

    assertEquals(TransactionResult.SAME_ACCOUNT, result);
    assertAccountsUnchanged();
}

@Test
void testTransferFromNullAccount() {

    TransactionResult result = service.transfer(
        null, destination, new BigDecimal("100.00")
    );

    assertEquals(TransactionResult.INVALID_ACCOUNT, result);
    assertAccountsUnchanged();
}

@Test
void testTransferToNullAccount() {

    TransactionResult result = service.transfer(
        source, null, new BigDecimal("100.00")
    );

    assertEquals(TransactionResult.INVALID_ACCOUNT, result);
    assertAccountsUnchanged();
}

/**
 * Verifies that neither account has been modified.
 */
private void assertAccountsUnchanged() {

    assertEquals(
        new BigDecimal("500.00"), source.getBalance()
    );

    assertEquals(
        new BigDecimal("200.00"), destination.getBalance()
    );

    assertTrue(source.getTransactionHistory().isEmpty());
    assertTrue(destination.getTransactionHistory().isEmpty());
}

// DATA INTEGRITY TESTS 

@Test
void testTransferPreservesTotalBalance() {

    BigDecimal totalBefore =
        source.getBalance().add(destination.getBalance());

    TransactionResult result = service.transfer(
        source, destination, new BigDecimal("125.50")
    );

    BigDecimal totalAfter =
        source.getBalance().add(destination.getBalance());

    assertEquals(TransactionResult.SUCCESS, result);
    assertEquals(totalBefore, totalAfter);
}

@Test
void testMultipleTransactions() {

    assertEquals(
        TransactionResult.SUCCESS,
        service.deposit(source, new BigDecimal("100.00"))
    );

    assertEquals(
        TransactionResult.SUCCESS,
        service.withdraw(source, new BigDecimal("50.00"))
    );

    assertEquals(
        TransactionResult.SUCCESS,
        service.transfer(
            source, destination, new BigDecimal("200.00")
        )
    );

    assertEquals(new BigDecimal("350.00"), source.getBalance());
    assertEquals(new BigDecimal("400.00"), destination.getBalance());

    assertEquals(3, source.getTransactionHistory().size());
    assertEquals(1, destination.getTransactionHistory().size());

    assertEquals(
        TransactionType.DEPOSIT,
        source.getTransactionHistory().get(0).getType()
    );

    assertEquals(
        TransactionType.WITHDRAWAL,
        source.getTransactionHistory().get(1).getType()
    );

    assertEquals(
        TransactionType.TRANSFER,
        source.getTransactionHistory().get(2).getType()
    );
}

@Test
void testFailedWithdrawalPreservesExistingHistory() {

    assertEquals(
        TransactionResult.SUCCESS,
        service.deposit(source, new BigDecimal("100.00"))
    );

    Transaction existingTransaction =
        source.getTransactionHistory().get(0);

    TransactionResult result = service.withdraw(
        source, new BigDecimal("700.00")
    );

    assertEquals(TransactionResult.INSUFFICIENT_FUNDS, result);
    assertEquals(new BigDecimal("600.00"), source.getBalance());
    assertEquals(1, source.getTransactionHistory().size());

    assertSame(
        existingTransaction,
        source.getTransactionHistory().get(0)
    );
}

@Test
void testFailedTransferPreservesExistingHistory() {

    assertEquals(
        TransactionResult.SUCCESS,
        service.deposit(source, new BigDecimal("100.00"))
    );

    assertEquals(
        TransactionResult.SUCCESS,
        service.deposit(destination, new BigDecimal("50.00"))
    );

    Transaction sourceRecord =
        source.getTransactionHistory().get(0);

    Transaction destinationRecord =
        destination.getTransactionHistory().get(0);

    TransactionResult result = service.transfer(
        source, destination, new BigDecimal("700.00")
    );

    assertEquals(TransactionResult.INSUFFICIENT_FUNDS, result);

    assertEquals(new BigDecimal("600.00"), source.getBalance());
    assertEquals(new BigDecimal("250.00"), destination.getBalance());

    assertEquals(1, source.getTransactionHistory().size());
    assertEquals(1, destination.getTransactionHistory().size());

    assertSame(sourceRecord, source.getTransactionHistory().get(0));
    assertSame(destinationRecord, destination.getTransactionHistory().get(0));
}

@Test
void testTransactionAmountNormalization() {

    TransactionResult result = service.deposit(
        source, new BigDecimal("100.000")
    );

    assertEquals(TransactionResult.SUCCESS, result);
    assertEquals(new BigDecimal("600.00"), source.getBalance());

    assertEquals(
        new BigDecimal("100.00"),
        source.getTransactionHistory().get(0).getAmount()
    );
}

@Test
void testMonetaryPrecision() {

    BankAccount account = new BankAccount(
        "0003", BigDecimal.ZERO
    );

    assertEquals(
        TransactionResult.SUCCESS,
        service.deposit(account, new BigDecimal("0.10"))
    );

    assertEquals(
        TransactionResult.SUCCESS,
        service.deposit(account, new BigDecimal("0.20"))
    );

    assertEquals(new BigDecimal("0.30"), account.getBalance());
}
}