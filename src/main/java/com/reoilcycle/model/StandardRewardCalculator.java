package com.reoilcycle.model;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class StandardRewardCalculator implements RewardCalculator {
    private static final BigDecimal POINTS_PER_KG = new BigDecimal("10");
    private static final BigDecimal POINTS_PER_RM = new BigDecimal("100");

    // 1 kg = 10 points, rounded down to a whole point
    @Override
    public int calculatePoints(BigDecimal verifiedKg) {
        return verifiedKg.multiply(POINTS_PER_KG)
                .setScale(0, RoundingMode.DOWN)
                .intValueExact();
    }

    // 100 points = RM1
    @Override
    public BigDecimal pointsToCash(int points) {
        return new BigDecimal(points).divide(POINTS_PER_RM, 2, RoundingMode.DOWN);
    }
}