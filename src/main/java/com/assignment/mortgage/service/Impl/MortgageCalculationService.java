package com.assignment.mortgage.service.Impl;

import com.assignment.mortgage.dto.MortgageCheckRequest;
import com.assignment.mortgage.dto.MortgageCheckResponse;
import com.assignment.mortgage.model.InterestRate;
import com.assignment.mortgage.service.InterestRateServiceI;
import com.assignment.mortgage.service.MortgageCalculationServiceI;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;

@Service
public class MortgageCalculationService implements MortgageCalculationServiceI {

    private static final BigDecimal MAX_INCOME_MULTIPLIER = BigDecimal.valueOf(4);
    private static final BigDecimal MONTHS_PER_YEAR = BigDecimal.valueOf(12);
    private static final BigDecimal PERCENTAGE_DIVISOR = BigDecimal.valueOf(1200);
    private static final int MONEY_SCALE = 2;
    private static final RoundingMode ROUNDING_MODE = RoundingMode.HALF_UP;
    private final InterestRateServiceI interestRateService;

    public MortgageCalculationService(InterestRateServiceI interestRateService) {
        this.interestRateService = interestRateService;
    }

    @Override
    public MortgageCheckResponse calculatePayment(MortgageCheckRequest request) {
        final InterestRate interestRate = interestRateService.getByMaturityPeriod(request.maturityPeriod());
        boolean incomeRuleSatisfied = request.loanValue().compareTo(request.income().multiply(MAX_INCOME_MULTIPLIER)) <= 0;
        boolean homeValueRuleSatisfied = request.loanValue().compareTo(request.homeValue()) <= 0;

        final boolean feasible = incomeRuleSatisfied && homeValueRuleSatisfied;

        BigDecimal monthlyCosts = calculateMonthlyPayment(
                request.loanValue(),
                interestRate.interestRate(),
                request.maturityPeriod());

        return new MortgageCheckResponse(feasible, monthlyCosts);
    }

    private BigDecimal calculateMonthlyPayment(BigDecimal principal,
                                               BigDecimal annualInterestRate,
                                               Integer maturityPeriod) {

        int numberOfPayments = maturityPeriod * MONTHS_PER_YEAR.intValue();

        BigDecimal monthlyInterestRate =
                annualInterestRate.divide(
                        PERCENTAGE_DIVISOR,
                        MathContext.DECIMAL128);

        if (monthlyInterestRate.compareTo(BigDecimal.ZERO) == 0) {
            return principal.divide(BigDecimal.valueOf(numberOfPayments), MONEY_SCALE, ROUNDING_MODE);
        }

        BigDecimal onePlusRate = BigDecimal.ONE.add(monthlyInterestRate);
        BigDecimal factor = onePlusRate.pow(numberOfPayments);
        BigDecimal numerator = principal
                .multiply(monthlyInterestRate)
                .multiply(factor);

        BigDecimal denominator = factor.subtract(BigDecimal.ONE);

        return numerator.divide(denominator, MONEY_SCALE, ROUNDING_MODE);
    }
}
