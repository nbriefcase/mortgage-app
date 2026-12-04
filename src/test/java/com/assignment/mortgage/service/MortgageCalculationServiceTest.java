package com.assignment.mortgage.service;

import com.assignment.mortgage.dto.MortgageCheckRequest;
import com.assignment.mortgage.dto.MortgageCheckResponse;
import com.assignment.mortgage.model.InterestRate;
import com.assignment.mortgage.service.Impl.InterestRateService;
import com.assignment.mortgage.service.Impl.MortgageCalculationService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class MortgageCalculationServiceTest {

    private InterestRateService interestRateService;
    private MortgageCalculationService calculationService;

    @BeforeEach
    void setUp() {
        interestRateService = mock(InterestRateService.class);
        calculationService = new MortgageCalculationService(interestRateService);
    }

    @Test
    void shouldReturnFeasibleWhenBothRulesAreSatisfied() {
        configureInterestRate(new BigDecimal("3.75"));
        MortgageCheckResponse response =
                calculationService.calculatePayment(validRequest("50000", "150000", "200000"));

        assertTrue(response.feasible());
        assertEquals(new BigDecimal("889.33"), response.monthlyCosts());
    }

    @Test
    void shouldReturnInfeasibleWhenLoanExceedsFourTimesIncome() {
        configureInterestRate(new BigDecimal("3.75"));
        MortgageCheckResponse response =
                calculationService.calculatePayment(validRequest("30000", "130000", "200000"));

        assertFalse(response.feasible());
        assertNotNull(response.monthlyCosts());
    }

    @Test
    void shouldAllowLoanEqualToFourTimesIncome() {
        configureInterestRate(new BigDecimal("3.75"));
        MortgageCheckResponse response =
                calculationService.calculatePayment(validRequest("50000", "200000", "250000"));
        assertTrue(response.feasible());
    }

    @Test
    void shouldReturnInfeasibleWhenLoanExceedsHomeValue() {
        configureInterestRate(new BigDecimal("3.75"));
        MortgageCheckResponse response =
                calculationService.calculatePayment(validRequest("50000", "180000", "150000"));
        assertFalse(response.feasible());
    }

    @Test
    void shouldAllowLoanEqualToHomeValue() {
        configureInterestRate(new BigDecimal("3.75"));
        MortgageCheckResponse response =
                calculationService.calculatePayment(validRequest("50000", "180000", "180000"));
        assertTrue(response.feasible());
    }

    private void configureInterestRate(BigDecimal rate) {
        when(interestRateService.getByMaturityPeriod(20)).thenReturn(new InterestRate(20, rate, Instant.now()));
    }

    private MortgageCheckRequest validRequest(String income, String loan, String homeValue) {
        return new MortgageCheckRequest(
                new BigDecimal(income),
                20,
                new BigDecimal(loan),
                new BigDecimal(homeValue));
    }
}
