package ca.uregina.ense375.bank.model;

import java.util.ArrayList;
import java.util.List;

public class User {

    private final String username;
    private final String password;
    private final List<BankAccount> accounts;

    public User(String username, String password) {

        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException(
                "Username cannot be null or blank"
            );
        }

        if (password == null || password.isEmpty()) {
            throw new IllegalArgumentException(
                "Password cannot be null or empty"
            );
        }

        this.username = username.trim();
        this.password = password;
        this.accounts = new ArrayList<>();
    }

    public String getUsername() {
        return username;
    }

    public boolean checkPassword(String password) {
        return this.password.equals(password);
    }

    public List<BankAccount> getAccounts() {
        return List.copyOf(accounts);
    }

    public void addAccount(BankAccount account) {

        if (account == null) {
            throw new IllegalArgumentException(
                "Account cannot be null"
            );
        }

        accounts.add(account);
    }
}