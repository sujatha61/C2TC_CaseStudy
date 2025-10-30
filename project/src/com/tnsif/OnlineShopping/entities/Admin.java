package com.tnsif.OnlineShopping.entities;


public class Admin extends User {

    public Admin(int userId, String username, String email) {
        super(userId, username, email);
    }

    @Override
    public String toString() {
        return String.format("Admin [userId=%d, username=%s, email=%s]", userId, username, email);
    }
}