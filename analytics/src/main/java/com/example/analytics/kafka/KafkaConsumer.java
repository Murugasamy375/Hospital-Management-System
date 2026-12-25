
package com.example.analytics.kafka;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.example.analytics.dto.BillingEvent;
import com.example.analytics.dto.PatientEvent;
import com.example.analytics.service.AnalyticsService;

@Service
public class KafkaConsumer {

    private static final Logger log =
            LoggerFactory.getLogger(KafkaConsumer.class);

    private final AnalyticsService analyticsService;

    public KafkaConsumer(AnalyticsService analyticsService) {
        this.analyticsService = analyticsService;
    }

    // Patient Kafka Consumer
    @KafkaListener(
            topics = "patient",
            groupId = "analytics-service"
    )
    public void consumePatientEvent(PatientEvent event) {

        log.info("Received Patient Event: PatientId={}, Name={}",
                event.getPatientId(),
                event.getName());

        analyticsService.savePatient(event);

        log.info("Patient information saved in Analytics DB");
    }


    // Billing Kafka Consumer
    @KafkaListener(
            topics = "billing-events",
            groupId = "analytics-service",
            containerFactory = "billingKafkaListenerContainerFactory"
    )
    public void consumeBillingEvent(BillingEvent event) {

        log.info("Received Billing Event: Type={}, BillId={}, Status={}",
                event.getEventType(),
                event.getBillId(),
                event.getStatus());

        analyticsService.saveBilling(event);

        log.info("Billing information processed in Analytics DB");
    }
}
