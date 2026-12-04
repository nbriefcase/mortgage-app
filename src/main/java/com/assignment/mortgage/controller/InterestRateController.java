package com.assignment.mortgage.controller;

import com.assignment.mortgage.dto.InterestRateResponse;
import com.assignment.mortgage.service.InterestRateServiceI;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/interest-rates")
public class InterestRateController {

    private final InterestRateServiceI interestRateService;

    public InterestRateController(InterestRateServiceI interestRateService) {
        this.interestRateService = interestRateService;
    }

    @GetMapping
    public ResponseEntity<List<InterestRateResponse>> getInterestRates() {

        List<InterestRateResponse> allInterestRates = interestRateService.getAllInterestRates();
        return ResponseEntity.ok(
                allInterestRates
        );
    }
}
