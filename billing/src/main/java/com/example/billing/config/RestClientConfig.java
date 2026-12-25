
package com.example.billing.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

    @Bean
    public RestClient patientRestClient() {

        return RestClient.builder()
                .baseUrl("http://Patient:8080/patients")
                .build();
    }
}
