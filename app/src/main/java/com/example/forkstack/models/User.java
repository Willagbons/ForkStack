package com.example.forkstack.models;

import java.util.UUID;

public class User {
    private final String id;
    // Username set by the user.
    // Unique to all users.
    private final String username;
    private final String email;
    private final String password;
    private boolean isLoggedIn;

    public User(String username, String email, String password) {
        this.id = String.valueOf(UUID.randomUUID());
        this.username = username;
        this.email = email;
        this.password = password;
        this.isLoggedIn = false;
    }

    //used for existing users.
    public User(String id, String username, String email, String password, boolean isLoggedIn) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.password = password;
        this.isLoggedIn = isLoggedIn;
    }

    // Getters
    public String getId() {
        return this.id;
    }
    public String getUsername() {
        return this.username;
    }

    public String getEmail() {
        return this.email;
    }

    // To be replaced by hashed password.
    public String getPassword() {
        return this.password;
    }

    public boolean getIsLoggedIn() {
        return this.isLoggedIn;
    }

    // Setters
    public void setIsLoggedIn(boolean isLoggedIn) {
        this.isLoggedIn = isLoggedIn;
    }
}