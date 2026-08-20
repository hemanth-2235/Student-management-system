package model;

public class Admin {

    private final String username = "admin";
    private final String password = "admin123";

    public boolean login(String username, String password) {
        return this.username.equals(username) &&
               this.password.equals(password);
    }
}