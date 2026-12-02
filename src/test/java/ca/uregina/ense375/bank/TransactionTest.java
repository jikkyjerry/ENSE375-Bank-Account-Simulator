package ca.uregina.ense375.bank;

import ca.uregina.ense375.bank.model.Transaction;
import ca.uregina.ense375.bank.model.TransactionType;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class TransactionTest {

    @Test
    void testDepositDescription() {
        Transaction transaction = new Transaction(
            TransactionType.DEPOSIT,
            new BigDecimal("100.00"),
            null,
            "0001"
        );

        assertEquals(
            "Deposit: $100.00 into account 0001",
            transaction.toString()
        );
    }

    @Test
    void testWithdrawalDescription() {
        Transaction transaction = new Transaction(
            TransactionType.WITHDRAWAL,
            new BigDecimal("50.00"),
            "0001",
            null
        );

        assertEquals(
            "Withdrawal: $50.00 from account 0001",
            transaction.toString()
        );
    }

    @Test
    void testTransferDescription() {
        Transaction transaction = new Transaction(
            TransactionType.TRANSFER,
            new BigDecimal("200.00"),
            "0001",
            "0002"
        );

        assertEquals(
            "Transfer: $200.00 from account 0001 to account 0002",
            transaction.toString()
        );
    }
}
