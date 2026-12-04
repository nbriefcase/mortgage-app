package com.assignment.mortgage.repository.Impl;

import com.assignment.mortgage.config.InterestRateProperties;
import com.assignment.mortgage.model.InterestRate;
import com.assignment.mortgage.repository.InterestRateRepositoryI;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Repository
public class InterestRateRepository implements InterestRateRepositoryI {

    private final InterestRateProperties properties;
    private Map<Integer, InterestRate> interestRates = Map.of();

    public InterestRateRepository(InterestRateProperties properties) {
        this.properties = properties;
    }

    @PostConstruct
    public void initialize() {
        final Instant now = Instant.now();
        final Map<Integer, InterestRate> rates =
                properties.interestRates()
                        .stream()
                        .map(rate -> new InterestRate(
                                rate.maturityPeriod(),
                                rate.interestRate(),
                                now))
                        .collect(Collectors.toMap(
                                InterestRate::maturityPeriod,
                                Function.identity(),
                                (first, second) -> {
                                    throw new IllegalStateException("Duplicate maturity period: " + first.maturityPeriod());
                                }
                        ));

        interestRates = Map.copyOf(rates);
    }

    @Override
    public List<InterestRate> findAll() {
        return List.copyOf(interestRates.values())
                .stream()
                .sorted((a, b) -> a.maturityPeriod().compareTo(b.maturityPeriod()))
                .toList();
    }

    @Override
    public InterestRate findByMaturityPeriod(Integer maturityPeriod) {
        return interestRates.get(maturityPeriod);
    }
}
