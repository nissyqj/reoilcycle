package com.reoilcycle.model;

import java.math.BigDecimal;

public class Wallet {
    private final int points;
    private final BigDecimal cashBalance;
    private final BigDecimal pendingCash;

    public Wallet(int points, BigDecimal cashBalance, BigDecimal pendingCash) {
        this.points = points;
        this.cashBalance = cashBalance;
        this.pendingCash = pendingCash;
    }

    public int getPoints() { return points; }
    public BigDecimal getCashBalance() { return cashBalance; }
    public BigDecimal getPendingCash() { return pendingCash; }

    // Cash that is not already waiting for approval
    public BigDecimal getAvailableCash() {
        return cashBalance.subtract(pendingCash);
    }
}