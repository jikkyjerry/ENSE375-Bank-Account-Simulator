//Robert
package ca.uregina.ense375.bank.model;
import java.math.BigDecimal;

public class Transaction {

private final TransactionType type;
private final BigDecimal amount;
private final String sourceAccountNumber;
private final String destinationAccountNumber;

public Transaction(
    TransactionType type,
    BigDecimal amount,
    String sourceAccountNumber,
    String destinationAccountNumber)
    {
    this.type = type;
    this.amount = amount;
    this.sourceAccountNumber = sourceAccountNumber;
    this.destinationAccountNumber = destinationAccountNumber;
    }

public TransactionType getType() {
        return type;
}
public BigDecimal getAmount() {
        return amount;
}
public String getSourceAccountNumber() {
        return sourceAccountNumber;
}
public String getDestinationAccountNumber() {
        return destinationAccountNumber;
}

@Override
    public String toString() {
        return switch (type) {
            case DEPOSIT ->
                "Deposit: $" + amount.toPlainString()
                + " into account " + destinationAccountNumber;

            case WITHDRAWAL ->
                "Withdrawal: $" + amount.toPlainString()
                + " from account " + sourceAccountNumber;

            case TRANSFER ->
                "Transfer: $" + amount.toPlainString()
                + " from account " + sourceAccountNumber
                + " to account " + destinationAccountNumber;
        };
    }
}