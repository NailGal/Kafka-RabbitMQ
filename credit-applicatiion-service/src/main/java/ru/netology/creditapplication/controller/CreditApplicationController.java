package ru.netology.creditapplication.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ru.netology.creditapplication.model.CreditApplication;
import ru.netology.creditapplication.service.CreditApplicationService;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/credit")
@RequiredArgsConstructor
public class CreditApplicationController {
    private final CreditApplicationService service;

    @PostMapping("/apply")
    public Long applyForCredit(@RequestBody CreditRequest request) {
        CreditApplication application = service.createApplication(
                request.getAmount(),
                request.getTerm(),
                request.getIncome(),
                request.getCurrentDebt(),
                request.getCreditRating()
        );
        return application.getId();
    }

    @GetMapping("/status/{id}")
    public String getStatus(@PathVariable Long id) {
        // Implementation for status retrieval
        return "Status";
    }
}

class CreditRequest {
    private BigDecimal amount;
    private Integer term;
    private BigDecimal income;
    private BigDecimal currentDebt;
    private Integer creditRating;

    // Getters and setters
    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public Integer getTerm() {
        return term;
    }

    public void setTerm(Integer term) {
        this.term = term;
    }

    public BigDecimal getIncome() {
        return income;
    }

    public void setIncome(BigDecimal income) {
        this.income = income;
    }

    public BigDecimal getCurrentDebt() {
        return currentDebt;
    }

    public void setCurrentDebt(BigDecimal currentDebt) {
        this.currentDebt = currentDebt;
    }

    public Integer getCreditRating() {
        return creditRating;
    }

    public void setCreditRating(Integer creditRating) {
        this.creditRating = creditRating;
    }
}