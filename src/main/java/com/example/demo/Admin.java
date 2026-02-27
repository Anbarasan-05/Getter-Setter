package com.example.demo;

public class Admin extends User {

    private String role;

    public Admin(int id, String name, String role) {
        super(id, name); // Call parent constructor
        this.role = role;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String manageUsers() {
        return "Admin is managing users.";
    }
}