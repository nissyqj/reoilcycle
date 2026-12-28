package com.reoilcycle.model;

public class Admin extends User {
    public Admin(int id, String username, String fullName, String phone) {
        super(id, username, fullName, phone);
    }

    @Override
    public String getDashboardTitle() {
        return "Admin Dashboard";
    }
}