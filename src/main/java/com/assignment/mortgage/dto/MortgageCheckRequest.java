package com.assignment.mortgage.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record MortgageCheckRequest(
        @NotNull
        @DecimalMin(value = "0.01")
        BigDecimal income,

        @NotNull
        @Positive
        @Max(50)
        Integer maturityPeriod,

        @NotNull
        @DecimalMin(value = "0.01")
        BigDecimal loanValue,

        @NotNull
        @DecimalMin(value = "0.01")
        BigDecimal homeValue
) {
}
