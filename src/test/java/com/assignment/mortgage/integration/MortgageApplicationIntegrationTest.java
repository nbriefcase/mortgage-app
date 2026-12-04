package com.assignment.mortgage.integration;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class MortgageApplicationIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldReturnInterestRates() throws Exception {

        mockMvc.perform(get("/api/interest-rates"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].maturityPeriod").exists())
                .andExpect(jsonPath("$[0].interestRate").exists())
                .andExpect(jsonPath("$[0].lastUpdate").exists());
    }

    @Test
    void shouldCalculateMortgageSuccessfully() throws Exception {
        final String request = """
                {
                    "income": 50000,
                    "maturityPeriod": 20,
                    "loanValue": 150000,
                    "homeValue": 200000
                }
                """;

        mockMvc.perform(post("/api/mortgage-check")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(request))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.feasible").value(true))
                .andExpect(jsonPath("$.monthlyCosts").value(889.33));
    }

    @Test
    void shouldReturnBadRequestForInvalidInput() throws Exception {

        String request = """
                {
                    "income": -100,
                    "maturityPeriod": 20,
                    "loanValue": 150000,
                    "homeValue": 200000
                }
                """;

        mockMvc.perform(post("/api/mortgage-check")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(request))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldReturnNotFoundForUnknownMaturityPeriod() throws Exception {

        String request = """
                {
                    "income": 50000,
                    "maturityPeriod": 40,
                    "loanValue": 150000,
                    "homeValue": 200000
                }
                """;

        mockMvc.perform(post("/api/mortgage-check")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(request))
                .andExpect(status().isNotFound());
    }
}

