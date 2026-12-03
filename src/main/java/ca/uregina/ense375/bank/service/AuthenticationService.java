// Ethan
package ca.uregina.ense375.bank.service;

import ca.uregina.ense375.bank.model.User;
import java.util.ArrayList;
import java.util.List;

public class AuthenticationService {

    private User currentUser;
    private final List<User> users = new ArrayList<>();

    public AuthenticationService(List<User> users) {
        for (User user : users) {
            addUser(user);
        }
    }

    // Authenticate the user using their credentials.
    public boolean authenticate(String username, String password) {

        // Reject login attempts when already logged in.
        if (isLoggedIn()) {
            return false;
        }

        // Reject invalid credentials.
        if (username == null || username.isBlank()) {
            return false;
        }

        if (password == null || password.isEmpty()) {
            return false;
        }

        // Search for a user with matching credentials.
        for (User user : users) {
            if (user.getUsername().equals(username.trim())
                    && user.checkPassword(password)) {

                currentUser = user;
                return true;
            }
        }

        return false;
    }

    // Add a new user to the list.
    public void addUser(User user) {

        if (user == null) {
            throw new IllegalArgumentException(
                "User cannot be null"
            );
        }

        for (User existingUser : users) {
            if (existingUser.getUsername().equals(user.getUsername())) {
                throw new IllegalArgumentException(
                    "Username already exists"
                );
            }
        }

        users.add(user);
    }

    // Determine whether a user is currently logged in.
    public boolean isLoggedIn() {
        return currentUser != null;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    // Log out the current user.
    public void logout() {
        currentUser = null;
    }
}