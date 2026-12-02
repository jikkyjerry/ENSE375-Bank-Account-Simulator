package ca.uregina.ense375.bank.service;

import java.math.BigDecimal;

import ca.uregina.ense375.bank.model.BankAccount;
import ca.uregina.ense375.bank.model.TransactionResult;

/**
 * Validates banking transactions before they are processed.
 */
public class TransactionValidator {

    public TransactionResult validateDeposit(
            BankAccount account, BigDecimal amount) {

        if (account == null) {
            return TransactionResult.INVALID_ACCOUNT;
        }

        if (!isValidAmount(amount)) {
            return TransactionResult.INVALID_AMOUNT;
        }

        return TransactionResult.SUCCESS;
    }

    /**
     * Validates a withdrawal request.
     */
    public TransactionResult validateWithdrawal(
            BankAccount account, BigDecimal amount) {

        if (account == null) {
            return TransactionResult.INVALID_ACCOUNT;
        }

        if (!isValidAmount(amount)) {
            return TransactionResult.INVALID_AMOUNT;
        }

        BigDecimal balance = account.getBalance();

        if (amount.compareTo(balance) > 0) {
            return TransactionResult.INSUFFICIENT_FUNDS;
        }

        return TransactionResult.SUCCESS;
    }

    /**
     * Validates a transfer between two different accounts.
     */
    public TransactionResult validateTransfer(
            BankAccount source,
            BankAccount destination,
            BigDecimal amount) {

        if (source == null || destination == null) {
            return TransactionResult.INVALID_ACCOUNT;
        }

        if (source.getAccountNumber().equals(
                destination.getAccountNumber())) {
            return TransactionResult.SAME_ACCOUNT;
        }

        return validateWithdrawal(source, amount);
    }

    /**
     * Determines whether a monetary amount is positive
     * and does not contain fractional cents.
     */
    private boolean isValidAmount(BigDecimal amount) {

        if (amount == null) {
            return false;
        }

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            return false;
        }

        if (amount.stripTrailingZeros().scale() > 2) {
            return false;
        }

        return true;
    }
}