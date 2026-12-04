package com.assignment.mortgage.controller;

import com.assignment.mortgage.dto.MortgageCheckRequest;
import com.assignment.mortgage.dto.MortgageCheckResponse;
import com.assignment.mortgage.service.MortgageCalculationServiceI;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/mortgage-check")
public class MortgageCheckController {

    private final MortgageCalculationServiceI mortgageCalculationService;

    public MortgageCheckController(MortgageCalculationServiceI mortgageCalculationService) {
        this.mortgageCalculationService = mortgageCalculationService;
    }

    @PostMapping
    public ResponseEntity<MortgageCheckResponse> checkMortgage(@Valid @RequestBody MortgageCheckRequest request) {
        return ResponseEntity.ok(mortgageCalculationService.calculatePayment(request));
    }
}
