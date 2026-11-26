package ca.uregina.ense375.bank.view;

public class BankView {

    public void displayMenu() {
        System.out.println("============================");
        System.out.println("   BANK ACCOUNT SIMULATOR");
        System.out.println("============================");
        System.out.println("1. Login");
        System.out.println("2. Create Account");
        System.out.println("3. View Balance");
        System.out.println("4. Deposit");
        System.out.println("5. Withdraw");
        System.out.println("6. Transfer");
        System.out.println("7. Transaction History");
        System.out.println("8. Logout");
        System.out.print("Enter your choice: ");
    }
}