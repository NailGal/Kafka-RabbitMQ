package ru.netology.creditapplication.service;

import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import ru.netology.creditapplication.model.CreditApplication;
import ru.netology.creditapplication.model.CreditApplicationEvent;
import ru.netology.creditapplication.repository.CreditApplicationRepository;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class CreditApplicationService {
    private final CreditApplicationRepository repository;
    private final KafkaTemplate<String, CreditApplicationEvent> kafkaTemplate;

    public CreditApplication createApplication(BigDecimal amount, Integer term,
                                               BigDecimal income, BigDecimal currentDebt,
                                               Integer creditRating) {
        CreditApplication application = new CreditApplication();
        application.setAmount(amount);
        application.setTerm(term);
        application.setIncome(income);
        application.setCurrentDebt(currentDebt);
        application.setCreditRating(creditRating);
        application = repository.save(application);

        CreditApplicationEvent event = new CreditApplicationEvent();
        event.setApplicationId(application.getId());
        event.setAmount(amount);
        event.setTerm(term);
        event.setIncome(income);
        event.setCurrentDebt(currentDebt);
        event.setCreditRating(creditRating);

        kafkaTemplate.send("credit-applications", event);
        return application;
    }
}
