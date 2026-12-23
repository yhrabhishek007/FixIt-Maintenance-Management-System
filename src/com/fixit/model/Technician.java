package com.fixit.model;

public class Technician extends Person {
    public Technician(String id, String name, String email, String password) {
        super(id, name, email, password);
    }
    @Override public String getRole() { return "TECHNICIAN"; }
    @Override public void showDashboard() {
        System.out.println("\n--- TECHNICIAN DASHBOARD ---\n1. View assigned complaints\n2. Update complaint status\n3. Logout");
    }
}
