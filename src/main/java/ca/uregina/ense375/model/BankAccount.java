//Ethan
package ca.uregina.ense375.model;
import java.math.BigDecimal;
//do we want names for the account? Or just account number and owner? Updating?
public class BankAccount {
    private final String accountNumber;//account number
    private BigDecimal balance;//account balance
    private final User owner;//account owner
    private String accountName;//account name

    public BankAccount(String accountNumber, BigDecimal balance, User owner, String accountName) {
        //check for illegal arguments for account number, balance, and owner
        if(accountNumber == null || accountNumber.isBlank()) {
            throw new IllegalArgumentException("Account number cannot be null or empty");
        }
        if(balance == null || balance.compareTo(BigDecimal.ZERO) < 0) {//BigDecimal.ZERO is 0 as a BigDecimal object
            //compareTo returns -1 if balance is less than 0, 0 if balance is equal to 0, and 1 if balance is greater than 0
            throw new IllegalArgumentException("Balance cannot be null or negative");
        }
        if(owner == null) {
            //checks if owner is null
            throw new IllegalArgumentException("Owner cannot be null");
        }
        //assign the account number + balance
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.owner = owner;
        this.accountName = accountName;
    }
    
    //update the account name
    public void setAccountName(String accountName) {
        if(accountName == null || accountName.isBlank()) {
            throw new IllegalArgumentException("Account name cannot be null or empty");
        }
        this.accountName = accountName;
    }

    //basic retrieval for account number, balance, name, and owner
    public String getAccountNumber() {
        return accountNumber;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public String getAccountName() {
        return accountName;
    }

    public User getOwner() {
        return owner;
    }
};