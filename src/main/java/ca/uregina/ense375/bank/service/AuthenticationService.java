//Ethan
/*
- authenticate valid credentials
- reject invalid credentials
 */
package ca.uregina.ense375.bank.service;
import ca.uregina.ense375.model.User;
import java.util.ArrayList;//allows a dynamically sized array of users to be created, Java standard library class
public class AuthenticationService {
    private User currentUser;//current user logged in
    private ArrayList<User> users = new ArrayList<User>();//list of users, initialized as an empty list
    public boolean authenticate(String username, String password) {
        //check for illegal username and password
        if(username == null || username.isBlank()) {
            throw new IllegalArgumentException("Username cannot be null or empty");
        }
        if(password == null || password.isBlank()) {
            throw new IllegalArgumentException("Password cannot be null or empty");
        }
        //check if the username and password match the current user
        for(User user : users) {
            if(user.getUsername().equals(username) && user.getPassword().equals(password)) {
                currentUser = user;
                return true;
            }
        }
        //if(currentUser != null && currentUser.getUsername().equals(username) && currentUser.getPassword().equals(password)) {
        //    return true;}
        return false;//return false if the username and password do not match the current user
    }
    //add a new user to the list
    public void addUser(User user) {
        //check for illegal user
        if(user == null) {
            throw new IllegalArgumentException("User cannot be null");
    }
    //check if the username already exists
    for(User existingUser : users) {
        if(existingUser.getUsername().equals(user.getUsername())) {
            throw new IllegalArgumentException("Username already exists");
        }
    }
    users.add(user);
    }
    //basic retrieval for current user
    public User getCurrentUser() {
        return currentUser;
    }
    //set the current user to null when logging out
    public void logout() {
        currentUser = null;
    }


};