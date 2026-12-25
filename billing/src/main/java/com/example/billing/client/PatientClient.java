
package com.example.billing.client;

import java.util.List;
import java.util.UUID;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import com.example.billing.dto.PatientResponseDto;

@Component
public class PatientClient {

    private final RestClient restClient;

    public PatientClient(RestClient patientRestClient) {
        this.restClient = patientRestClient;
    }

    public List<PatientResponseDto> getPatients(List<UUID> patientIds) {

        return restClient.post()
                .uri("/bulk")
                .body(patientIds)
                .retrieve()
                .body(new ParameterizedTypeReference<
                        List<PatientResponseDto>>() {});
    }
}
