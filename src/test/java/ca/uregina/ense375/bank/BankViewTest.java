
package ca.uregina.ense375.bank;

import ca.uregina.ense375.bank.view.BankView;
import java.util.Scanner;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.assertNull;

class BankViewTest {

    private int readChoice(String input) {
        try (Scanner scanner = new Scanner(input)) {
            BankView view = new BankView(scanner);
            return view.getMenuChoice();
        }
    }

    @Test
    void testLowerBoundary() {
        assertEquals(1, readChoice("1\n"));
    }

    @Test
    void testUpperBoundary() {
        assertEquals(8, readChoice("8\n"));
    }

    @Test
    void testAboveLowerBoundary() {
        assertEquals(2, readChoice("2\n"));
    }

    @Test
    void testBelowUpperBoundary() {
        assertEquals(7, readChoice("7\n"));
    }

    @Test
    void testValidMiddleChoice() {
        assertEquals(4, readChoice("4\n"));
    }

    @Test
    void testBelowLowerBoundary() {
        assertEquals(1, readChoice("0\n1\n"));
    }

    @Test
    void testAboveUpperBoundary() {
        assertEquals(8, readChoice("9\n8\n"));
    }

    @Test
    void testNegativeInput() {
        assertEquals(3, readChoice("-1\n3\n"));
    }

    @Test
    void testAlphabeticInput() {
        assertEquals(2, readChoice("abc\n2\n"));
    }

    @Test
    void testDecimalInput() {
        assertEquals(4, readChoice("2.5\n4\n"));
    }

    @Test
    void testEmptyInput() {
        assertEquals(5, readChoice("\n5\n"));
    }

    @Test
    void testEndOfInput() {
        assertEquals(-1, readChoice(""));
    }

    @Test
    void testGetUsername() {
        try (Scanner scanner = new Scanner("jeremiah\n")) {
            BankView view = new BankView(scanner);
            assertEquals("jeremiah", view.getUsername());
        }
    }

    @Test
    void testUsernameWithSpaces() {
        try (Scanner scanner = new Scanner("  jeremiah  \n")) {
            BankView view = new BankView(scanner);
            assertEquals("jeremiah", view.getUsername());
        }
    }

    @Test
    void testGetPassword() {
        try (Scanner scanner = new Scanner("Pass123\n")) {
            BankView view = new BankView(scanner);
            assertEquals("Pass123", view.getPassword());
        }
    }

    @Test
    void testPasswordWithSpaces() {
        try (Scanner scanner = new Scanner(" Pass123 \n")) {
            BankView view = new BankView(scanner);
            assertEquals(" Pass123 ", view.getPassword());
        }
    }

    @Test
    void testGetAccountNumber() {
        try (Scanner scanner = new Scanner("001234\n")) {
            BankView view = new BankView(scanner);
            assertEquals("001234", view.getAccountNumber());
        }
    }

    @Test
    void testAccountNumberWithSpaces() {
        try (Scanner scanner = new Scanner(" 001234 \n")) {
            BankView view = new BankView(scanner);
            assertEquals("001234", view.getAccountNumber());
        }
    }

    @Test
    void testUsernameEndOfInput() {
        try (Scanner scanner = new Scanner("")) {
            BankView view = new BankView(scanner);
            assertNull(view.getUsername());
        }
    }

    @Test
    void testPasswordEndOfInput() {
        try (Scanner scanner = new Scanner("")) {
            BankView view = new BankView(scanner);
            assertNull(view.getPassword());
        }
    }

    @Test
    void testAccountNumberEndOfInput() {
        try (Scanner scanner = new Scanner("")) {
            BankView view = new BankView(scanner);
            assertNull(view.getAccountNumber());
        }
    }

    @Test
    void testDisplayMessage() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;

        try (Scanner scanner = new Scanner("")) {
            System.setOut(new PrintStream(output));

            BankView view = new BankView(scanner);
            view.displayMessage("Login successful");

            assertEquals(
                "Login successful" + System.lineSeparator(),
                output.toString()
            );
        } finally {
            System.setOut(originalOut);
        }
    }

    @Test
    void testDisplayError() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;

        try (Scanner scanner = new Scanner("")) {
            System.setOut(new PrintStream(output));

            BankView view = new BankView(scanner);
            view.displayError("Invalid credentials");

            assertEquals(
                "Error: Invalid credentials" + System.lineSeparator(),
                output.toString()
            );
        } finally {
            System.setOut(originalOut);
        }
    }
}
