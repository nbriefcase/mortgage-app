package com.assignment.mortgage.config;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.util.List;

@Validated
@ConfigurationProperties(prefix = "mortgage")
public record InterestRateProperties(
        @NotEmpty
        List<@Valid Rate> interestRates
) {

    public record Rate(
            @NotNull
            @Positive
            Integer maturityPeriod,

            @NotNull
            @DecimalMin("0.0")
            @DecimalMax("100.0")
            BigDecimal interestRate
    ) {
    }
}
