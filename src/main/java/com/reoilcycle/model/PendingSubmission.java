package com.reoilcycle.model;

import java.math.BigDecimal;

public class PendingSubmission {
    private final int id;
    private final String customerName;
    private final String phone;
    private final BigDecimal submittedKg;

    public PendingSubmission(int id, String customerName, String phone, BigDecimal submittedKg) {
        this.id = id;
        this.customerName = customerName;
        this.phone = phone;
        this.submittedKg = submittedKg;
    }

    public int getId() { return id; }
    public String getCustomerName() { return customerName; }
    public String getPhone() { return phone; }
    public BigDecimal getSubmittedKg() { return submittedKg; }
}