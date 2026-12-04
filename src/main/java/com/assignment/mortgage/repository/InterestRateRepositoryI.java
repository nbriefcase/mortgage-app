package com.assignment.mortgage.repository;

import com.assignment.mortgage.model.InterestRate;

import java.util.List;

public interface InterestRateRepositoryI {
    List<InterestRate> findAll();
    InterestRate findByMaturityPeriod(Integer maturityPeriod);
}
