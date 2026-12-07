package com.saurabh.playground.sec1602;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Bean;
import org.springframework.test.context.DynamicPropertyRegistrar;
import org.testcontainers.kafka.KafkaContainer;
import org.testcontainers.utility.DockerImageName;

@TestConfiguration(proxyBeanMethods = false)
public class TestcontainersConfiguration {


    @Bean
    @ServiceConnection
    KafkaContainer kafkaContainer() {
        return new KafkaContainer(DockerImageName.parse("apache/kafka-native:4.1.0"));
    }

    @Bean
    DynamicPropertyRegistrar kafkaBinderProperties(
            KafkaContainer kafkaContainer) {

        return registry -> registry.add(
                "spring.cloud.stream.kafka.binder.brokers",
                kafkaContainer::getBootstrapServers
        );
    }
}
