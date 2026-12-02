package ca.uregina.ense375.bank.service;

import java.math.BigDecimal;

import ca.uregina.ense375.bank.model.BankAccount;
import ca.uregina.ense375.bank.model.Transaction;
import ca.uregina.ense375.bank.model.TransactionType;
import ca.uregina.ense375.bank.model.TransactionResult;

/**
 * Executes validated banking transactions and records
 * completed transactions in the affected accounts.
 */
public class TransactionService {

    private final TransactionValidator validator;

    public TransactionService(TransactionValidator validator) {
        this.validator = validator;
    }

    /**
     * Deposits money into a bank account.
     * Rejected deposits do not modify account state.
     */
    public TransactionResult deposit(
            BankAccount account, BigDecimal amount) {

        TransactionResult result =
            validator.validateDeposit(account, amount);

        if (result != TransactionResult.SUCCESS) {
            return result;
        }

        amount = amount.setScale(2);

        account.credit(amount);

        Transaction transaction = new Transaction(
            TransactionType.DEPOSIT,
            amount,
            null,
            account.getAccountNumber()
        );

        account.addTransaction(transaction);

        return TransactionResult.SUCCESS;
    }

    /**
     * Withdraws money from a bank account.
     * Rejected withdrawals do not modify account state.
     */
    public TransactionResult withdraw(
            BankAccount account, BigDecimal amount) {

        TransactionResult result =
            validator.validateWithdrawal(account, amount);

        if (result != TransactionResult.SUCCESS) {
            return result;
        }

        amount = amount.setScale(2);

        account.debit(amount);

        Transaction transaction = new Transaction(
            TransactionType.WITHDRAWAL,
            amount,
            account.getAccountNumber(),
            null
        );

        account.addTransaction(transaction);

        return TransactionResult.SUCCESS;
    }

    /**
     * Transfers money between two different bank accounts.
     * Successful transfers are recorded in both accounts.
     * Rejected transfers do not modify either account.
     */
    public TransactionResult transfer(
            BankAccount source,
            BankAccount destination,
            BigDecimal amount) {

        TransactionResult result =
            validator.validateTransfer(source, destination, amount);

        if (result != TransactionResult.SUCCESS) {
            return result;
        }

        amount = amount.setScale(2);

        source.debit(amount);
        destination.credit(amount);

        Transaction transaction = new Transaction(
            TransactionType.TRANSFER,
            amount,
            source.getAccountNumber(),
            destination.getAccountNumber()
        );

        source.addTransaction(transaction);
        destination.addTransaction(transaction);

        return TransactionResult.SUCCESS;
    }
}