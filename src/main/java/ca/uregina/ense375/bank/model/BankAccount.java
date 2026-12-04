package ca.uregina.ense375.bank.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class BankAccount {

    private final String accountNumber;
    private BigDecimal balance;
    private final List<Transaction> transactionHistory;

    /**
     * Creates a bank account with a valid account number
     * and non-negative initial balance.
     */
    public BankAccount(String accountNumber, BigDecimal balance) {

        if (accountNumber == null || accountNumber.isBlank()) {
            throw new IllegalArgumentException(
                "Account number cannot be null or blank"
            );
        }

        if (balance == null || balance.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                "Balance cannot be null or negative"
            );
        }

        if (balance.stripTrailingZeros().scale() > 2) {
            throw new IllegalArgumentException(
                "Balance cannot contain fractional cents"
            );
        }

        this.accountNumber = accountNumber.trim();
        this.balance = balance.setScale(2);
        this.transactionHistory = new ArrayList<>();
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    /**
     * Adds a valid positive amount to the account balance.
     */
    public void credit(BigDecimal amount) {

        validateAmount(amount);
        balance = balance.add(amount).setScale(2);
    }

    /**
     * Subtracts a valid positive amount from the account balance.
     * Prevents the account balance from becoming negative.
     */
    public void debit(BigDecimal amount) {

        validateAmount(amount);

        if (amount.compareTo(balance) > 0) {
            throw new IllegalArgumentException(
                "Insufficient funds"
            );
        }

        balance = balance.subtract(amount).setScale(2);
    }

    /**
     * Records a completed transaction.
     */
    public void addTransaction(Transaction transaction) {

        if (transaction == null) {
            throw new IllegalArgumentException(
                "Transaction cannot be null"
            );
        }

        transactionHistory.add(transaction);
    }

    /**
     * Returns an unmodifiable copy of the transaction history.
     */
    public List<Transaction> getTransactionHistory() {
        return List.copyOf(transactionHistory);
    }

    /**
     * Protects the account from invalid monetary amounts.
     */
    private void validateAmount(BigDecimal amount) {

        if (amount == null ||
                amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                "Amount must be positive"
            );
        }

        if (amount.stripTrailingZeros().scale() > 2) {
            throw new IllegalArgumentException(
                "Amount cannot contain fractional cents"
            );
        }
    }
}