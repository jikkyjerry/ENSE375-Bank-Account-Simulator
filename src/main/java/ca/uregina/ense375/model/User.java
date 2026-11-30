//Ethan
package ca.uregina.ense375.model;
public class User{
    private final String username;//user account username
    private final String password;//user account password
    public User(String username, String password) {
        //check for illegal arguments for username and password
        if(username == null || username.isEmpty()) {
            throw new IllegalArgumentException("Username cannot be null or empty");
        }
        if(password == null || password.isEmpty()) {
            throw new IllegalArgumentException("Password cannot be null or empty");
        }
        //assign the username + password
        this.username = username;
        this.password = password;
    }
    //basic retrieval for username and password
    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

};