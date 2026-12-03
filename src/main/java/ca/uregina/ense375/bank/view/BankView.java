package ca.uregina.ense375.bank.view;

import java.util.Scanner;
import java.math.BigDecimal;

public class BankView {

    private final Scanner scanner;

    public BankView() {
        this(new Scanner(System.in));
    }

    public BankView(Scanner scanner) {
        this.scanner = scanner;
    }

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

    public int getMenuChoice() {
        while (scanner.hasNextLine()) {
            String input = scanner.nextLine().trim();

            try {
                int choice = Integer.parseInt(input);

                if (choice >= 1 && choice <= 8) {
                    return choice;
                }
            } catch (NumberFormatException e) {
                // Invalid numeric input.
            }

            System.out.print(
                "Invalid choice. Enter a number from 1 to 8: "
            );
        }

        return -1;
    }
    
   public String getUsername() {
      System.out.print("Enter username: ");
      return scanner.hasNextLine() ? scanner.nextLine().trim() : null;
  }

  public String getPassword() {
      System.out.print("Enter password: ");
      return scanner.hasNextLine() ? scanner.nextLine() : null;
  }

  public String getAccountNumber() {
      System.out.print("Enter account number: ");
      return scanner.hasNextLine() ? scanner.nextLine().trim() : null;
  }

  public BigDecimal getAmount() {
      System.out.print("Enter amount: ");

      if (!scanner.hasNextLine()) {
         return null;
      }

      String input = scanner.nextLine().trim();

      try {
         return new BigDecimal(input);
      } catch (NumberFormatException e) {
         return null;
      }
  }

  public void displayMessage(String message) {
      System.out.println(message);
  }

  public void displayError(String message) {
      System.out.println("Error: " + message);
  }
}