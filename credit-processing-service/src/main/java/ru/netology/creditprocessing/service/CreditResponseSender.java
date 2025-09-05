package ru.netology.creditprocessing.service;

import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreditResponseSender {
    private final RabbitTemplate rabbitTemplate;

    public void sendResponse(Long applicationId, boolean isApproved) {
        CreditResponse response = new CreditResponse();
        response.setApplicationId(applicationId);
        response.setStatus(isApproved ? "APPROVED" : "DENIED");
        rabbitTemplate.convertAndSend("credit-responses", response);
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