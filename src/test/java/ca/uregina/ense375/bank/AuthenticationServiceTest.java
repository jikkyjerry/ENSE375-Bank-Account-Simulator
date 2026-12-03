package ca.uregina.ense375.bank;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import ca.uregina.ense375.bank.model.User;
import ca.uregina.ense375.bank.service.AuthenticationService;

class AuthenticationServiceTest {

    private AuthenticationService authenticationService;
    private User user1;
    private User user2;

    @BeforeEach
    void setUp() {
        user1 = new User("demo", "Pass123");
        user2 = new User("ethan", "Pass456");

        authenticationService =
            new AuthenticationService(List.of(user1, user2));
    }

    // ==================== INITIAL STATE ====================

    @Test
    void testInitiallyLoggedOut() {
        assertFalse(authenticationService.isLoggedIn());
        assertNull(authenticationService.getCurrentUser());
    }

    // ==================== VALID LOGIN ====================

    @Test
    void testValidLogin() {
        assertTrue(
            authenticationService.authenticate("demo", "Pass123")
        );

        assertTrue(authenticationService.isLoggedIn());
        assertSame(user1, authenticationService.getCurrentUser());
    }

    @Test
    void testLoginWithSecondUser() {
        assertTrue(
            authenticationService.authenticate("ethan", "Pass456")
        );

        assertTrue(authenticationService.isLoggedIn());
        assertSame(user2, authenticationService.getCurrentUser());
    }

    @Test
    void testUsernameWithSurroundingSpaces() {
        assertTrue(
            authenticationService.authenticate(
                "  demo  ", "Pass123"
            )
        );

        assertSame(user1, authenticationService.getCurrentUser());
    }

    // ==================== INVALID LOGIN ====================

    @Test
    void testIncorrectUsername() {
        assertFalse(
            authenticationService.authenticate("unknown", "Pass123")
        );

        assertLoggedOut();
    }

    @Test
    void testIncorrectPassword() {
        assertFalse(
            authenticationService.authenticate("demo", "WrongPassword")
        );

        assertLoggedOut();
    }

    @Test
    void testNullUsername() {
        assertFalse(
            authenticationService.authenticate(null, "Pass123")
        );

        assertLoggedOut();
    }

    @Test
    void testEmptyUsername() {
        assertFalse(
            authenticationService.authenticate("", "Pass123")
        );

        assertLoggedOut();
    }

    @Test
    void testBlankUsername() {
        assertFalse(
            authenticationService.authenticate("   ", "Pass123")
        );

        assertLoggedOut();
    }

    @Test
    void testNullPassword() {
        assertFalse(
            authenticationService.authenticate("demo", null)
        );

        assertLoggedOut();
    }

    @Test
    void testEmptyPassword() {
        assertFalse(
            authenticationService.authenticate("demo", "")
        );

        assertLoggedOut();
    }

    @Test
    void testBlankPassword() {
        assertFalse(
            authenticationService.authenticate("demo", "   ")
        );

        assertLoggedOut();
    }

    @Test
    void testUsernameCaseSensitivity() {
        assertFalse(
            authenticationService.authenticate("DEMO", "Pass123")
        );

        assertLoggedOut();
    }

    @Test
    void testPasswordCaseSensitivity() {
        assertFalse(
            authenticationService.authenticate("demo", "pass123")
        );

        assertLoggedOut();
    }

    @Test
    void testPasswordWithAdditionalSpaces() {
        assertFalse(
            authenticationService.authenticate("demo", " Pass123 ")
        );

        assertLoggedOut();
    }

    // ==================== STATE TRANSITIONS ====================

    @Test
    void testLogoutAfterSuccessfulLogin() {
        assertTrue(
            authenticationService.authenticate("demo", "Pass123")
        );

        authenticationService.logout();

        assertLoggedOut();
    }

    @Test
    void testLoginWhileAlreadyLoggedIn() {
        assertTrue(
            authenticationService.authenticate("demo", "Pass123")
        );

        assertFalse(
            authenticationService.authenticate("ethan", "Pass456")
        );

        assertTrue(authenticationService.isLoggedIn());
        assertSame(user1, authenticationService.getCurrentUser());
    }

    @Test
    void testInvalidLoginWhileAlreadyLoggedIn() {
        assertTrue(
            authenticationService.authenticate("demo", "Pass123")
        );

        assertFalse(
            authenticationService.authenticate("demo", "WrongPassword")
        );

        assertTrue(authenticationService.isLoggedIn());
        assertSame(user1, authenticationService.getCurrentUser());
    }

    @Test
    void testLogoutWhileAlreadyLoggedOut() {
        authenticationService.logout();

        assertLoggedOut();
    }

    @Test
    void testLoginAfterLogout() {
        assertTrue(
            authenticationService.authenticate("demo", "Pass123")
        );

        authenticationService.logout();
        assertLoggedOut();

        assertTrue(
            authenticationService.authenticate("ethan", "Pass456")
        );

        assertTrue(authenticationService.isLoggedIn());
        assertSame(user2, authenticationService.getCurrentUser());
    }

    @Test
    void testValidLoginAfterFailedLogin() {
        assertFalse(
            authenticationService.authenticate("demo", "WrongPassword")
        );

        assertLoggedOut();

        assertTrue(
            authenticationService.authenticate("demo", "Pass123")
        );

        assertSame(user1, authenticationService.getCurrentUser());
    }

    // ==================== USER MANAGEMENT ====================

    @Test
    void testAddNewUser() {
        User newUser = new User("jeremiah", "Pass789");

        authenticationService.addUser(newUser);

        assertTrue(
            authenticationService.authenticate(
                "jeremiah", "Pass789"
            )
        );

        assertSame(newUser, authenticationService.getCurrentUser());
    }

    @Test
    void testAddNullUser() {
        assertThrows(IllegalArgumentException.class, () ->
            authenticationService.addUser(null)
        );
    }

    @Test
    void testAddDuplicateUsername() {
        User duplicate = new User("demo", "DifferentPassword");

        assertThrows(IllegalArgumentException.class, () ->
            authenticationService.addUser(duplicate)
        );
    }

    @Test
    void testAuthenticationWithNoUsers() {
        AuthenticationService emptyService =
            new AuthenticationService(List.of());

        assertFalse(
            emptyService.authenticate("demo", "Pass123")
        );

        assertFalse(emptyService.isLoggedIn());
        assertNull(emptyService.getCurrentUser());
    }

    @Test
    void testConstructorWithDuplicateUsers() {
        User duplicate = new User("demo", "DifferentPassword");

        assertThrows(IllegalArgumentException.class, () ->
            new AuthenticationService(List.of(user1, duplicate))
        );
    }

    // ==================== HELPER METHOD ====================

    private void assertLoggedOut() {
        assertFalse(authenticationService.isLoggedIn());
        assertNull(authenticationService.getCurrentUser());
    }
}