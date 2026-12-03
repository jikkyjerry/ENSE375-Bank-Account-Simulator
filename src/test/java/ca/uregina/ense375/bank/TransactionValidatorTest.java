package ca.uregina.ense375.bank;

import java.math.BigDecimal;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

import ca.uregina.ense375.bank.model.BankAccount;
import ca.uregina.ense375.bank.model.TransactionResult;
import ca.uregina.ense375.bank.service.TransactionValidator;

class TransactionValidatorTest {

    private TransactionValidator validator;
    private BankAccount source;
    private BankAccount destination;

    @BeforeEach
    void setUp() {
        validator = new TransactionValidator();

        source = new BankAccount(
            "0001", new BigDecimal("500.00")
        );

        destination = new BankAccount(
            "0002", new BigDecimal("200.00")
        );
    }

//DEPOSIT TESTS 

@Test
void testValidDeposit() {
    assertEquals(
        TransactionResult.SUCCESS,
        validator.validateDeposit(
            source, new BigDecimal("100.00")
        )
    );
}

@Test
void testZeroDeposit() {
    assertEquals(
        TransactionResult.INVALID_AMOUNT,
        validator.validateDeposit(
            source, BigDecimal.ZERO
        )
    );
}

@Test
void testNegativeDeposit() {
    assertEquals(
        TransactionResult.INVALID_AMOUNT,
        validator.validateDeposit(
            source, new BigDecimal("-50.00")
        )
    );
}

@Test
void testNullDepositAmount() {
    assertEquals(
        TransactionResult.INVALID_AMOUNT,
        validator.validateDeposit(source, null)
    );
}

@Test
void testDepositWithFractionalCents() {
    assertEquals(
        TransactionResult.INVALID_AMOUNT,
        validator.validateDeposit(
            source, new BigDecimal("10.001")
        )
    );
}

@Test
void testDepositIntoNullAccount() {
    assertEquals(
        TransactionResult.INVALID_ACCOUNT,
        validator.validateDeposit(
            null, new BigDecimal("100.00")
        )
    );
}

//WITHDRAWAL BOUNDARY VALUE ANALYSIS

// BVA-01: Immediately below minimum valid amount
@Test
void testWithdrawalBelowMinimum() {
    assertEquals(
        TransactionResult.INVALID_AMOUNT,
        validator.validateWithdrawal(
            source, new BigDecimal("0.00")
        )
    );
}

// BVA-02: Minimum valid amount
@Test
void testWithdrawalAtMinimum() {
    assertEquals(
        TransactionResult.SUCCESS,
        validator.validateWithdrawal(
            source, new BigDecimal("0.01")
        )
    );
}

// BVA-03: Immediately above minimum
@Test
void testWithdrawalAboveMinimum() {
    assertEquals(
        TransactionResult.SUCCESS,
        validator.validateWithdrawal(
            source, new BigDecimal("0.02")
        )
    );
}

// BVA-04: Nominal amount
@Test
void testWithdrawalNominalAmount() {
    assertEquals(
        TransactionResult.SUCCESS,
        validator.validateWithdrawal(
            source, new BigDecimal("250.00")
        )
    );
}

// BVA-05: Immediately below maximum
@Test
void testWithdrawalBelowMaximum() {
    assertEquals(
        TransactionResult.SUCCESS,
        validator.validateWithdrawal(
            source, new BigDecimal("499.99")
        )
    );
}

// BVA-06: Maximum valid amount
@Test
void testWithdrawalAtMaximum() {
    assertEquals(
        TransactionResult.SUCCESS,
        validator.validateWithdrawal(
            source, new BigDecimal("500.00")
        )
    );
}

// BVA-07: Immediately above maximum
@Test
void testWithdrawalAboveMaximum() {
    assertEquals(
        TransactionResult.INSUFFICIENT_FUNDS,
        validator.validateWithdrawal(
            source, new BigDecimal("500.01")
        )
    );
}

//WITHDRAWAL EQUIVALENCE CLASSES 

// EC1: Negative amount
@Test
void testNegativeWithdrawal() {
    assertEquals(
        TransactionResult.INVALID_AMOUNT,
        validator.validateWithdrawal(
            source, new BigDecimal("-50.00")
        )
    );
}

// EC3: Valid positive amount
@Test
void testValidWithdrawal() {
    assertEquals(
        TransactionResult.SUCCESS,
        validator.validateWithdrawal(
            source, new BigDecimal("100.00")
        )
    );
}

// EC4: Amount exceeding balance
@Test
void testWithdrawalInsufficientFunds() {
    assertEquals(
        TransactionResult.INSUFFICIENT_FUNDS,
        validator.validateWithdrawal(
            source, new BigDecimal("600.00")
        )
    );
}

// EC5: Fractional cents
@Test
void testWithdrawalWithFractionalCents() {
    assertEquals(
        TransactionResult.INVALID_AMOUNT,
        validator.validateWithdrawal(
            source, new BigDecimal("10.001")
        )
    );
}

// EC6: Missing amount
@Test
void testNullWithdrawalAmount() {
    assertEquals(
        TransactionResult.INVALID_AMOUNT,
        validator.validateWithdrawal(source, null)
    );
}

// EC7: Missing account
@Test
void testWithdrawalFromNullAccount() {
    assertEquals(
        TransactionResult.INVALID_ACCOUNT,
        validator.validateWithdrawal(
            null, new BigDecimal("100.00")
        )
    );
}

@Test
void testWithdrawalFromEmptyAccount() {
    BankAccount emptyAccount = new BankAccount(
        "0003", new BigDecimal("0.00")
    );

    assertEquals(
        TransactionResult.INSUFFICIENT_FUNDS,
        validator.validateWithdrawal(
            emptyAccount, new BigDecimal("0.01")
        )
    );
}

@Test
void testWithdrawalWithTrailingZeros() {
    assertEquals(
        TransactionResult.SUCCESS,
        validator.validateWithdrawal(
            source, new BigDecimal("100.000")
        )
    );
}

//TRANSFER TESTS

@Test
void testValidTransfer() {
    assertEquals(
        TransactionResult.SUCCESS,
        validator.validateTransfer(
            source, destination,
            new BigDecimal("100.00")
        )
    );
}

@Test
void testTransferEntireBalance() {
    assertEquals(
        TransactionResult.SUCCESS,
        validator.validateTransfer(
            source, destination,
            new BigDecimal("500.00")
        )
    );
}

@Test
void testTransferInsufficientFunds() {
    assertEquals(
        TransactionResult.INSUFFICIENT_FUNDS,
        validator.validateTransfer(
            source, destination,
            new BigDecimal("500.01")
        )
    );
}

@Test
void testZeroTransfer() {
    assertEquals(
        TransactionResult.INVALID_AMOUNT,
        validator.validateTransfer(
            source, destination, BigDecimal.ZERO
        )
    );
}

@Test
void testNegativeTransfer() {
    assertEquals(
        TransactionResult.INVALID_AMOUNT,
        validator.validateTransfer(
            source, destination,
            new BigDecimal("-100.00")
        )
    );
}

@Test
void testNullTransferAmount() {
    assertEquals(
        TransactionResult.INVALID_AMOUNT,
        validator.validateTransfer(
            source, destination, null
        )
    );
}

@Test
void testTransferWithFractionalCents() {
    assertEquals(
        TransactionResult.INVALID_AMOUNT,
        validator.validateTransfer(
            source, destination,
            new BigDecimal("10.001")
        )
    );
}

@Test
void testTransferFromNullAccount() {
    assertEquals(
        TransactionResult.INVALID_ACCOUNT,
        validator.validateTransfer(
            null, destination,
            new BigDecimal("100.00")
        )
    );
}

@Test
void testTransferToNullAccount() {
    assertEquals(
        TransactionResult.INVALID_ACCOUNT,
        validator.validateTransfer(
            source, null,
            new BigDecimal("100.00")
        )
    );
}

@Test
void testTransferToSameAccount() {
    assertEquals(
        TransactionResult.SAME_ACCOUNT,
        validator.validateTransfer(
            source, source,
            new BigDecimal("100.00")
        )
    );
}

@Test
void testTransferToSameAccountNumber() {
    BankAccount duplicateAccount = new BankAccount(
        "0001", new BigDecimal("500.00")
    );

    assertEquals(
        TransactionResult.SAME_ACCOUNT,
        validator.validateTransfer(
            source, duplicateAccount,
            new BigDecimal("100.00")
        )
    );
}

//DATA INTEGRITY TEST 

@Test
void testValidationDoesNotModifyAccounts() {

    validator.validateDeposit(
        source, new BigDecimal("100.00")
    );

    validator.validateWithdrawal(
        source, new BigDecimal("100.00")
    );

    validator.validateTransfer(
        source, destination,
        new BigDecimal("100.00")
    );

    assertEquals(
        new BigDecimal("500.00"),
        source.getBalance()
    );

    assertEquals(
        new BigDecimal("200.00"),
        destination.getBalance()
    );

    assertEquals(
        0, source.getTransactionHistory().size()
    );

    assertEquals(
        0, destination.getTransactionHistory().size()
    );
}
}

