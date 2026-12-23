package com.fixit.model;

public abstract class Person {
    private final String id;
    private String name;
    private String email;
    private String password;

    protected Person(String id, String name, String email, String password) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public boolean passwordMatches(String candidate) { return password.equals(candidate); }
    public abstract String getRole();
    public abstract void showDashboard();
}
