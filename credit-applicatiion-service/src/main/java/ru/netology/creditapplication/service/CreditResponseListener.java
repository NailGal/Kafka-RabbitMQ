package ru.netology.creditapplication.service;

import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;
import ru.netology.creditapplication.model.CreditApplication;
import ru.netology.creditapplication.model.Status;
import ru.netology.creditapplication.repository.CreditApplicationRepository;

@Service
@RequiredArgsConstructor
public class CreditResponseListener {
    private final CreditApplicationRepository repository;

    @RabbitListener(queues = "credit-responses")
    public void receiveResponse(CreditResponse response) {
        CreditApplication application = repository.findById(response.getApplicationId())
                .orElseThrow();

        // Преобразуем строку в Enum
        Status status = Status.valueOf(response.getStatus());
        application.setStatus(status);

        repository.save(application);
    }
}

class CreditResponse {
    private Long applicationId;
    private String status;

    // Getters and setters
    public Long getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(Long applicationId) {
        this.applicationId = applicationId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}