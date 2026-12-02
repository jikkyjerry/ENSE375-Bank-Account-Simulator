//Ethan
package ca.uregina.ense375.model;
import java.math.BigDecimal;
//do we want names for the account? Or just account number and owner? Updating?
public class BankAccount {
    private final String accountNumber;//account number
    private BigDecimal balance;//account balance
    private final User owner;//account owner
    public BankAccount(String accountNumber, BigDecimal balance, User owner) {
        //check for illegal arguments for account number, balance, and owner
        if(accountNumber == null || accountNumber.isEmpty()) {
            throw new IllegalArgumentException("ERROR: Account number cannot be null or empty");
        }
        if(balance == null || balance.compareTo(BigDecimal.ZERO) < 0) {//BigDecimal.ZERO is 0 as a BigDecimal object
            //compareTo returns -1 if balance is less than 0, 0 if balance is equal to 0, and 1 if balance is greater than 0
            throw new IllegalArgumentException("ERROR: Balance cannot be null or negative");
        }
        if(owner == null) {
            //checks if owner is null
            throw new IllegalArgumentException("ERROR: Owner cannot be null");
        }
        //assign the account number + balance
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.owner = owner;
    }

    //basic retrieval for account number, balance, and owner
    public String getAccountNumber() {
        return accountNumber;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public User getOwner() {
        return owner;
    }

    public void deposit(BigDecimal amount) {
        //check for illegal deposit amount
        if(amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("ERROR: Deposit amount cannot be null or negative or zero");
        }
        //add the deposit amount to the balance
        balance = balance.add(amount);
    }
    public void withdraw(BigDecimal amount) {
        //check for illegal withdraw amount
        if(amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("ERROR: Withdraw amount cannot be null or negative or zero");
        }
        //check if the withdraw amount is greater than the balance
        if(amount.compareTo(balance) > 0) {
            throw new IllegalArgumentException("ERROR: Insufficient funds for withdraw");
        }
        //subtract the withdraw amount from the balance
        balance = balance.subtract(amount);
    }


};