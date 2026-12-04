package com.assignment.mortgage.service;

import com.assignment.mortgage.dto.InterestRateResponse;
import com.assignment.mortgage.exception.InterestRateNotFoundException;
import com.assignment.mortgage.model.InterestRate;
import com.assignment.mortgage.repository.Impl.InterestRateRepository;
import com.assignment.mortgage.service.Impl.InterestRateService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class InterestRateServiceTest {

    private InterestRateRepository repository;
    private InterestRateService service;

    @BeforeEach
    void setUp() {
        repository = mock(InterestRateRepository.class);
        service = new InterestRateService(repository);
    }

    @Test
    void shouldReturnAllInterestRates() {

        when(repository.findAll()).thenReturn(List.of(
                new InterestRate(10, new BigDecimal("3.25"), Instant.now()),
                new InterestRate(20, new BigDecimal("3.75"), Instant.now())));

        List<InterestRateResponse> result = service.getAllInterestRates();

        assertEquals(2, result.size());
        assertEquals(10, result.get(0).maturityPeriod());
        assertEquals(20, result.get(1).maturityPeriod());
    }

    @Test
    void shouldReturnInterestRateByMaturityPeriod() {
        InterestRate rate = new InterestRate(20, new BigDecimal("3.75"), Instant.now());
        when(repository.findByMaturityPeriod(20)).thenReturn(rate);
        assertEquals(rate, service.getByMaturityPeriod(20));
    }

    @Test
    void shouldThrowExceptionWhenRateIsMissing() {
        when(repository.findByMaturityPeriod(40)).thenReturn(null);
        assertThrows(InterestRateNotFoundException.class, () -> service.getByMaturityPeriod(40));
    }
}
