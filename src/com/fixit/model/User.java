package com.fixit.model;

public class User extends Person {
    public User(String id, String name, String email, String password) {
        super(id, name, email, password);
    }
    @Override public String getRole() { return "USER"; }
    @Override public void showDashboard() {
        System.out.println("\n--- USER DASHBOARD ---\n1. Submit complaint\n2. View my complaints\n3. Track complaint\n4. Logout");
    }
}
