
package com.example.billing.producer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.example.billing.event.BillingEvent;

@Service
public class BillingProducer {

    private static final Logger log =
            LoggerFactory.getLogger(BillingProducer.class);

    private final KafkaTemplate<String, BillingEvent> kafkaTemplate;

    public BillingProducer(KafkaTemplate<String, BillingEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendBillingEvent(BillingEvent event) {

        kafkaTemplate.send(
                "billing-events",
                event.getBillId().toString(),
                event
        ).whenComplete((result, exception) -> {

            if (exception == null) {
                log.info("Billing event published successfully: {}",
                        event.getEventType());
            } else {
                log.error("Failed to publish billing event", exception);
            }

        });
    }
}
