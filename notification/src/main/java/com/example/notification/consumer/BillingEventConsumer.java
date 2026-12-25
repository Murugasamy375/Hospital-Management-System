
package com.example.notification.consumer;

import java.util.UUID;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.example.notification.service.NotificationService;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class BillingEventConsumer {

    private final NotificationService notificationService;

    private final ObjectMapper objectMapper = new ObjectMapper();

    public BillingEventConsumer(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @KafkaListener(
        topics = "billing-events",
        groupId = "notification-group"
    )
    public void consumeBillingEvent(String message) throws Exception {

        JsonNode event = objectMapper.readTree(message);

        String eventType = event.get("eventType").asText();

        Long billId = event.get("billId").asLong();

        UUID patientId = UUID.fromString(
            event.get("patientId").asText()
        );

        String amount = event.get("amount").asText();

        String status = event.get("status").asText();

        String notificationMessage = null;

        if ("BILL_CREATED".equals(eventType)) {
            notificationMessage =
                "Your bill #" + billId +
                " has been created. Amount: " + amount +
                ". Status: " + status + ".";

        } else if ("BILL_PAID".equals(eventType)) {
            notificationMessage =
                "Payment received for bill #" + billId +
                ". Amount: " + amount + ".";
        }

        if (notificationMessage != null) {
            notificationService.createFromBillingEvent(
                patientId,
                notificationMessage
            );
        }
    }
}
