package ru.netology.creditprocessing.service;

import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import ru.netology.creditprocessing.model.CreditApplicationEvent;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class CreditApplicationListener {
    private final CreditResponseSender responseSender;

    @KafkaListener(topics = "credit-applications", groupId = "credit-group")
    public void processApplication(CreditApplicationEvent event) {
        boolean isApproved = calculateApproval(event);
        responseSender.sendResponse(event.getApplicationId(), isApproved);
    }

    private boolean calculateApproval(CreditApplicationEvent event) {
        BigDecimal totalDebt = event.getCurrentDebt().add(
                event.getAmount().multiply(BigDecimal.valueOf(0.05)) // Пример расчета
        );
        return totalDebt.compareTo(event.getIncome().multiply(BigDecimal.valueOf(0.5))) <= 0;
    }
}
