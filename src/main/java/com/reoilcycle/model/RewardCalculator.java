package com.reoilcycle.model;

import java.math.BigDecimal;

public interface RewardCalculator {
    int calculatePoints(BigDecimal verifiedKg);

    BigDecimal pointsToCash(int points);
}