package com.reoilcycle.model;

import java.math.BigDecimal;

public class MonthlySummary {
    private final String month;
    private final BigDecimal totalKg;
    private final int totalPoints;

    public MonthlySummary(String month, BigDecimal totalKg, int totalPoints) {
        this.month = month;
        this.totalKg = totalKg;
        this.totalPoints = totalPoints;
    }

    public String getMonth() { return month; }
    public BigDecimal getTotalKg() { return totalKg; }
    public int getTotalPoints() { return totalPoints; }
}