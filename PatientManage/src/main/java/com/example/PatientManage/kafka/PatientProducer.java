package com.example.PatientManage.kafka;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.example.PatientManage.dto.PatientEvent;
import com.example.PatientManage.model.Patient;

@Service
public class PatientProducer {

    private static final Logger log =
            LoggerFactory.getLogger(PatientProducer.class);

    private final KafkaTemplate<String, PatientEvent> kafkaTemplate;

    public PatientProducer(KafkaTemplate<String, PatientEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishPatientCreated(Patient patient) {

        PatientEvent event = new PatientEvent(
                "PATIENT_CREATED",
                patient.getId().toString(),
                patient.getName()
        );

        kafkaTemplate.send("patient", event.getPatientId(), event)
                .whenComplete((result, exception) -> {

                    if (exception == null) {
                        log.info("Patient event published successfully: {}",
                                event.getPatientId());
                    } else {
                        log.error("Failed to publish patient event",
                                exception);
                    }
                });
    }
}