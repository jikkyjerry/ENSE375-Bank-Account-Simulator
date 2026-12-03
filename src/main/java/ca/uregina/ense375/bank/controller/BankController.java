// Jeremiah
package ca.uregina.ense375.bank.controller;

import java.math.BigDecimal;

import ca.uregina.ense375.bank.view.BankView;
import ca.uregina.ense375.bank.model.BankAccount;
import ca.uregina.ense375.bank.model.User;
import ca.uregina.ense375.bank.model.Transaction;
import ca.uregina.ense375.bank.model.TransactionResult;
import ca.uregina.ense375.bank.service.AuthenticationService;
import ca.uregina.ense375.bank.service.AccountService;
import ca.uregina.ense375.bank.service.TransactionService;

public class BankController {

    private final BankView view;
    private final AuthenticationService authenticationService;
    private final AccountService accountService;
    private final TransactionService transactionService;

    public BankController(
            BankView view,
            AuthenticationService authenticationService,
            AccountService accountService,
            TransactionService transactionService) {

        this.view = view;
        this.authenticationService = authenticationService;
        this.accountService = accountService;
        this.transactionService = transactionService;
    }

    public void run() {

        while (true) {
            view.displayMenu();
            int choice = view.getMenuChoice();

            if (choice == -1) {
                authenticationService.logout();
                return;
            }

            if (choice != 1 &&
                    !authenticationService.isLoggedIn()) {
                view.displayError("Please login first.");
                continue;
            }

            switch (choice) {
                case 1 -> handleLogin();
                case 2 -> handleCreateAccount();
                case 3 -> handleViewBalance();
                case 4 -> handleDeposit();
                case 5 -> handleWithdrawal();
                case 6 -> handleTransfer();
                case 7 -> handleTransactionHistory();
                case 8 -> handleLogout();
            }
        }
    }

    private void handleLogin() {

        if (authenticationService.isLoggedIn()) {
            view.displayError("Already logged in.");
            return;
        }

        String username = view.getUsername();
        String password = view.getPassword();

        if (authenticationService.authenticate(
                username, password)) {
            view.displayMessage("Login successful.");
        } else {
            view.displayError("Invalid credentials.");
        }
    }

    private void handleCreateAccount() {

        User user = authenticationService.getCurrentUser();
        String accountNumber = view.getAccountNumber();

        view.displayMessage("Enter initial balance.");
        BigDecimal initialBalance = view.getAmount();

        try {
            accountService.createAccount(
                    user, accountNumber, initialBalance);

            view.displayMessage(
                    "Account created successfully.");

        } catch (IllegalArgumentException e) {
            view.displayError(e.getMessage());
        }
    }

    private BankAccount selectAccount() {

        String accountNumber = view.getAccountNumber();

        BankAccount account = accountService.findAccount(
                authenticationService.getCurrentUser(),
                accountNumber);

        if (account == null) {
            view.displayError("Account not found.");
        }

        return account;
    }

    private void handleViewBalance() {

        BankAccount account = selectAccount();

        if (account != null) {
            view.displayMessage(
                    "Balance: $" +
                    account.getBalance().toPlainString());
        }
    }

    private void handleDeposit() {

        BankAccount account = selectAccount();

        if (account == null) {
            return;
        }

        BigDecimal amount = view.getAmount();

        TransactionResult result =
                transactionService.deposit(account, amount);

        displayTransactionResult(result, "Deposit");
    }

    private void handleWithdrawal() {

        BankAccount account = selectAccount();

        if (account == null) {
            return;
        }

        BigDecimal amount = view.getAmount();

        TransactionResult result =
                transactionService.withdraw(account, amount);

        displayTransactionResult(result, "Withdrawal");
    }

    private void handleTransfer() {

        view.displayMessage("Select source account.");
        BankAccount source = selectAccount();

        if (source == null) {
            return;
        }

        view.displayMessage("Select destination account.");
        BankAccount destination = selectAccount();

        if (destination == null) {
            return;
        }

        BigDecimal amount = view.getAmount();

        TransactionResult result =
                transactionService.transfer(
                        source, destination, amount);

        displayTransactionResult(result, "Transfer");
    }

    private void handleTransactionHistory() {

        BankAccount account = selectAccount();

        if (account == null) {
            return;
        }

        if (account.getTransactionHistory().isEmpty()) {
            view.displayMessage("No transactions found.");
            return;
        }

        view.displayMessage("Transaction History:");

        for (Transaction transaction :
                account.getTransactionHistory()) {
            view.displayMessage(transaction.toString());
        }
    }

    private void handleLogout() {

        authenticationService.logout();
        view.displayMessage("Logout successful.");
    }

    private void displayTransactionResult(
            TransactionResult result, String operation) {

        switch (result) {
            case SUCCESS ->
                view.displayMessage(
                        operation + " successful.");

            case INVALID_AMOUNT ->
                view.displayError("Invalid amount.");

            case INSUFFICIENT_FUNDS ->
                view.displayError("Insufficient funds.");

            case INVALID_ACCOUNT ->
                view.displayError("Invalid account.");

            case SAME_ACCOUNT ->
                view.displayError(
                        "Cannot transfer to the same account.");
        }
    }
}