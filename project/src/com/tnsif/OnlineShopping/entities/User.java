package com.tnsif.OnlineShopping.entities;



public abstract class User {
    protected final int userId;
    protected String username;
    protected String email;

    protected User(int userId, String username, String email) {
        this.userId = userId;
        this.username = username;
        this.email = email;
    }

    public int getUserId() { return userId; }
    public String getUsername() { return username; }
    public String getEmail() { return email; }

    public void setUsername(String username) { this.username = username; }
    public void setEmail(String email) { this.email = email; }
}