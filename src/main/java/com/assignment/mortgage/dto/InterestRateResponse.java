package com.assignment.mortgage.dto;

import com.assignment.mortgage.model.InterestRate;

import java.math.BigDecimal;
import java.time.Instant;

public record InterestRateResponse(
        Integer maturityPeriod,
        BigDecimal interestRate,
        Instant lastUpdate
) {
    public static InterestRateResponse fromDto(InterestRate rate) {
        return new InterestRateResponse(
                rate.maturityPeriod(),
                rate.interestRate(),
                rate.lastUpdate());
    }
}
