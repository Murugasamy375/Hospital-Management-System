
package com.example.analytics.config;

import java.util.HashMap;
import java.util.Map;

import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.support.serializer.JsonDeserializer;

import com.example.analytics.dto.BillingEvent;

@Configuration
public class KafkaConsumerConfig {


@Bean
public ConsumerFactory<String, BillingEvent> billingConsumerFactory() {

    Map<String, Object> config = new HashMap<>();

    config.put(
        ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG,
        "localhost:9092"
    );

    config.put(
        ConsumerConfig.GROUP_ID_CONFIG,
        "analytics-service"
    );

    config.put(
        ConsumerConfig.AUTO_OFFSET_RESET_CONFIG,
        "earliest"
    );

    // Register Java 8 date/time support
    com.fasterxml.jackson.databind.ObjectMapper objectMapper =
            new com.fasterxml.jackson.databind.ObjectMapper();

    objectMapper.registerModule(
            new com.fasterxml.jackson.datatype.jsr310.JavaTimeModule()
    );

    objectMapper.disable(
            com.fasterxml.jackson.databind.SerializationFeature.WRITE_DATES_AS_TIMESTAMPS
    );

    JsonDeserializer<BillingEvent> deserializer =
            new JsonDeserializer<>(BillingEvent.class, objectMapper);

    deserializer.addTrustedPackages("com.example.analytics.dto");
    deserializer.ignoreTypeHeaders();

    return new DefaultKafkaConsumerFactory<>(
        config,
        new StringDeserializer(),
        deserializer
    );
}

    @Bean(name = "billingKafkaListenerContainerFactory")
    public ConcurrentKafkaListenerContainerFactory<String, BillingEvent>
            billingKafkaListenerContainerFactory() {

        ConcurrentKafkaListenerContainerFactory<String, BillingEvent> factory =
                new ConcurrentKafkaListenerContainerFactory<>();

        factory.setConsumerFactory(billingConsumerFactory());

        return factory;
    }
}
