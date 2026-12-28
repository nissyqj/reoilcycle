package com.reoilcycle.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class OilSubmission {
    private final int id;
    private final BigDecimal submittedKg;
    private final BigDecimal verifiedKg;
    private final int pointsEarned;
    private final String status;
    private final LocalDateTime submittedAt;

    public OilSubmission(int id, BigDecimal submittedKg, BigDecimal verifiedKg,
                         int pointsEarned, String status, LocalDateTime submittedAt) {
        this.id = id;
        this.submittedKg = submittedKg;
        this.verifiedKg = verifiedKg;
        this.pointsEarned = pointsEarned;
        this.status = status;
        this.submittedAt = submittedAt;
    }

    public int getId() { return id; }
    public BigDecimal getSubmittedKg() { return submittedKg; }
    public BigDecimal getVerifiedKg() { return verifiedKg; }
    public int getPointsEarned() { return pointsEarned; }
    public String getStatus() { return status; }
    public LocalDateTime getSubmittedAt() { return submittedAt; }
}