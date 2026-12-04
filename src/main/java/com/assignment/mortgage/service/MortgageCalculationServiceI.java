package com.assignment.mortgage.service;

import com.assignment.mortgage.dto.MortgageCheckRequest;
import com.assignment.mortgage.dto.MortgageCheckResponse;

public interface MortgageCalculationServiceI {
    MortgageCheckResponse calculatePayment(MortgageCheckRequest request);
}
