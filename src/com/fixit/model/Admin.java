package com.fixit.model;

public class Admin extends Person {
	public Admin(String id, String name, String email, String password) {
		super(id, name, email, password);
	}

	@Override
	public String getRole() {
		return "ADMIN";
	}

	@Override
	public void showDashboard() {
		System.out.println(
				"\n--- ADMIN DASHBOARD ---\n1. View all complaints\n2. Assign technician\n3. View report\n4. Logout");
	}
}
