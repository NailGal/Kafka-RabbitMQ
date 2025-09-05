package ru.netology.creditapplication.model;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class CreditApplicationEvent {
    private Long applicationId;
    private BigDecimal amount;
    private Integer term;
    private BigDecimal income;
    private BigDecimal currentDebt;
    private Integer creditRating;
}
