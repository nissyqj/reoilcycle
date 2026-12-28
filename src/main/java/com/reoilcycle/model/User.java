package com.reoilcycle.model;

public abstract class User {
    private final int id;
    private final String username;
    private final String fullName;
    private final String phone;

    protected User(int id, String username, String fullName, String phone) {
        this.id = id;
        this.username = username;
        this.fullName = fullName;
        this.phone = phone;
    }

    public int getId() { return id; }
    public String getUsername() { return username; }
    public String getFullName() { return fullName; }
    public String getPhone() { return phone; }

    // Each type of user has a different dashboard
    public abstract String getDashboardTitle();
}