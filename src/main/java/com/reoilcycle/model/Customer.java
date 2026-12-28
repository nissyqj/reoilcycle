package com.reoilcycle.model;

import java.math.BigDecimal;

public class Customer extends User {
    private final int pointBalance;
    private final BigDecimal cashBalance;

    public Customer(int id, String username, String fullName, String phone,
                    int pointBalance, BigDecimal cashBalance) {
        super(id, username, fullName, phone);
        this.pointBalance = pointBalance;
        this.cashBalance = cashBalance;
    }

    public int getPointBalance() { return pointBalance; }
    public BigDecimal getCashBalance() { return cashBalance; }

    @Override
    public String getDashboardTitle() {
        return "Customer Dashboard";
    }
}