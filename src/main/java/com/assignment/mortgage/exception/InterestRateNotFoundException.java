package com.assignment.mortgage.exception;

public class InterestRateNotFoundException extends RuntimeException {

    public InterestRateNotFoundException(Integer maturityPeriod) {
        super("No interest rate configured for maturity period: " + maturityPeriod);
    }
}
