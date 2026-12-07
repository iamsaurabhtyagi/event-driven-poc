package com.saurabh.playground.sec1602;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.kafka.KafkaContainer;
import org.testcontainers.utility.DockerImageName;

//@Testcontainers
@Import(TestcontainersConfiguration.class)
public abstract class AbstractTest {

    /*@Container
    static KafkaContainer kafkaContainer =
            new KafkaContainer(
                    DockerImageName.parse("apache/kafka-native:4.1.0")
            );

    @DynamicPropertySource
    static void kafkaProperties(DynamicPropertyRegistry registry) {
        registry.add(
                "spring.cloud.stream.kafka.binder.brokers",
                kafkaContainer::getBootstrapServers
        );
    }*/

    protected static final String ORDER_EVENTS = "order-events";
    protected static final String PHYSICAL_DELIVERY = "physical-delivery";
    protected static final String DIGITAL_DELIVERY = "digital-delivery";

    @Autowired
    protected StreamBridge streamBridge;


}
