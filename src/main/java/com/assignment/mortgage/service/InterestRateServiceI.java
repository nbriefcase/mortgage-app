package com.assignment.mortgage.service;

import com.assignment.mortgage.dto.InterestRateResponse;
import com.assignment.mortgage.model.InterestRate;

import java.util.List;

public interface InterestRateServiceI {
    List<InterestRateResponse> getAllInterestRates();
    InterestRate getByMaturityPeriod(Integer maturityPeriod);
}
