package com.assignment.mortgage.service.Impl;

import com.assignment.mortgage.dto.InterestRateResponse;
import com.assignment.mortgage.exception.InterestRateNotFoundException;
import com.assignment.mortgage.model.InterestRate;
import com.assignment.mortgage.repository.InterestRateRepositoryI;
import com.assignment.mortgage.service.InterestRateServiceI;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InterestRateService implements InterestRateServiceI {

    private final InterestRateRepositoryI repository;

    public InterestRateService(InterestRateRepositoryI repository) {
        this.repository = repository;
    }

    @Override
    public List<InterestRateResponse> getAllInterestRates() {

        return repository.findAll()
                .stream()
                .map(InterestRateResponse::fromDto)
                .toList();
    }

    @Override
    public InterestRate getByMaturityPeriod(Integer maturityPeriod) {
        InterestRate rate = repository.findByMaturityPeriod(maturityPeriod);

        if (rate == null) {
            throw new InterestRateNotFoundException(maturityPeriod);
        }
        return rate;
    }

}
