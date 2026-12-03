package ca.uregina.ense375.bank;

import java.util.List;

import ca.uregina.ense375.bank.controller.BankController;
import ca.uregina.ense375.bank.view.BankView;
import ca.uregina.ense375.bank.model.User;
import ca.uregina.ense375.bank.service.AuthenticationService;
import ca.uregina.ense375.bank.service.AccountService;
import ca.uregina.ense375.bank.service.TransactionService;
import ca.uregina.ense375.bank.service.TransactionValidator;

public class App {

    public static void main(String[] args) {

        User demoUser = new User("demo", "Password123!");

        AuthenticationService authenticationService =
                new AuthenticationService(List.of(demoUser));

        AccountService accountService =
                new AccountService();

        TransactionValidator validator =
                new TransactionValidator();

        TransactionService transactionService =
                new TransactionService(validator);

        BankView view = new BankView();

        BankController controller = new BankController(
                view,
                authenticationService,code TESTING.md
                accountService,
                transactionService
        );

        controller.run();
    }
}