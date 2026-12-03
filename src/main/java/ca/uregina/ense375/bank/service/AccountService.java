// Ethan
package ca.uregina.ense375.bank.service;

import ca.uregina.ense375.bank.model.BankAccount;
import ca.uregina.ense375.bank.model.User;

import java.math.BigDecimal;
import java.util.List;

public class AccountService {

    /**
     * Creates a new bank account and associates it with a user.
     */
    public BankAccount createAccount(
            User user,
            String accountNumber,
            BigDecimal initialBalance) {

        if (user == null) {
            throw new IllegalArgumentException(
                "User cannot be null"
            );
        }

        if (accountNumber == null || accountNumber.isBlank()) {
            throw new IllegalArgumentException(
                "Account number cannot be null or blank"
            );
        }

        // Check whether the user already owns this account number.
        if (findAccount(user, accountNumber) != null) {
            throw new IllegalArgumentException(
                "Account number already exists"
            );
        }

        // Create the account.
        BankAccount newAccount = new BankAccount(
            accountNumber, initialBalance
        );

        // Associate the account with the user.
        user.addAccount(newAccount);

        return newAccount;
    }

    /**
     * Finds an account belonging to the specified user.
     * Returns null if the account cannot be found.
     */
    public BankAccount findAccount(
            User user, String accountNumber) {

        if (user == null || accountNumber == null
                || accountNumber.isBlank()) {
            return null;
        }

        for (BankAccount account : user.getAccounts()) {
            if (account.getAccountNumber().equals(
                    accountNumber.trim())) {

                return account;
            }
        }

        return null;
    }

    /**
     * Returns all accounts belonging to the specified user.
     */
    public List<BankAccount> getAccounts(User user) {

        if (user == null) {
            throw new IllegalArgumentException(
                "User cannot be null"
            );
        }

        return user.getAccounts();
    }
}