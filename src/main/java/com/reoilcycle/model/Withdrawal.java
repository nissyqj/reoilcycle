package com.reoilcycle.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Withdrawal {
    private final int id;
    private final String customerName;
    private final BigDecimal amount;
    private final String status;
    private final LocalDateTime requestedAt;

    public Withdrawal(int id, String customerName, BigDecimal amount,
                      String status, LocalDateTime requestedAt) {
        this.id = id;
        this.customerName = customerName;
        this.amount = amount;
        this.status = status;
        this.requestedAt = requestedAt;
    }

    public int getId() { return id; }
    public String getCustomerName() { return customerName; }
    public BigDecimal getAmount() { return amount; }
    public String getStatus() { return status; }
    public LocalDateTime getRequestedAt() { return requestedAt; }
}