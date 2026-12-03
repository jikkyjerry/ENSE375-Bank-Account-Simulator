//Ethan
/*
- create new bank accounts
- retrieve account information
- update account details
 */
//need to add setAccountName method to BankAccount class
//finish explanations on this
package ca.uregina.ense375.bank.service;

import ca.uregina.ense375.model.BankAccount;
import ca.uregina.ense375.model.User;
import java.util.ArrayList;//same import as in AuthenticationService.java, allows a dynamically sized array of bank accounts to be created, Java standard library class
import java.math.BigDecimal;//import BigDecimal class 

public class AccountService {
    private final ArrayList<BankAccount> accounts = new ArrayList<BankAccount>();//list of bank accounts, initialized as an empty list

    public BankAccount createAccount(String accountNumber, User owner, String accountName, BigDecimal initialBalance) {
        //check if the account number already exists
        if(getAccount(accountNumber) != null) {
            throw new IllegalArgumentException("Account number already exists");
        }
        //check for illegal account number, owner, and initial balance
        if(accountNumber == null || accountNumber.isBlank()) {
            throw new IllegalArgumentException("Account number cannot be null or empty");
        }
        if(owner == null) {
            throw new IllegalArgumentException("Owner cannot be null");
        }
        if(initialBalance == null || initialBalance.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Initial balance cannot be null or negative");
        }
         //create a new bank account and assign its name
        BankAccount newAccount = new BankAccount(accountNumber, initialBalance, owner, accountName);
        newAccount.setAccountName(accountName);
        //add the new account to the list and return it
        accounts.add(newAccount);
        return newAccount;
    }
    //retrieve a bank account by account number
    public BankAccount getAccount(String accountNumber) {
        //check for illegal account number
        if(accountNumber == null || accountNumber.isBlank()) {
            throw new IllegalArgumentException("Account number cannot be null or empty");
        }
        //search for the account with the given account number
        for(BankAccount account : accounts) {
            if(account.getAccountNumber().equals(accountNumber)) {
                return account;
            }
        }
        return null;//return null if the account is not found
    }

    //retrieve all bank accounts owned by a specific user
    public ArrayList<BankAccount> getUserAccounts(User owner) {
        //check for illegal user
        if(owner == null) {
            throw new IllegalArgumentException("Owner cannot be null");
        }
        ArrayList<BankAccount> userAccounts = new ArrayList<BankAccount>();
        //search for the accounts owned by the given user
        for(BankAccount account : accounts) {
            if(account.getOwner().equals(owner)) {
                userAccounts.add(account);
            }
        }
        return userAccounts;
    }

    //update the account name for a specific bank account
    public void updateAccount(String accountNumber, String newAccountName){
       //retrieve the bank account
        BankAccount account = getAccount(accountNumber);

        //check if the account exists
        if(account == null) {
            throw new IllegalArgumentException("Account not found");
        }

        //update the account name
        account.setAccountName(newAccountName);
}

};