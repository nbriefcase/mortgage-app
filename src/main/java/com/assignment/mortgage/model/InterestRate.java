package com.assignment.mortgage.model;

import com.assignment.mortgage.dto.InterestRateResponse;

import java.math.BigDecimal;
import java.time.Instant;

public record InterestRate(
        Integer maturityPeriod,
        BigDecimal interestRate,
        Instant lastUpdate
) {
}
