package com.saurabh.playground.sec16.producer;

import com.saurabh.playground.sec16.dto.Order;
import com.saurabh.playground.sec16.dto.ProductType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;

import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Supplier;

@Configuration
public class ProducerConfig {

    private static final Logger log = LoggerFactory.getLogger(ProducerConfig.class);

    @Bean
    public Supplier<Message<Order>> producer() {
        var count = new AtomicInteger(0);
        return () -> {
            var id = count.incrementAndGet();
            var productType = id % 2 == 0 ? ProductType.PHYSICAL : ProductType.DIGITAL;
            var order = new Order(id, id, ThreadLocalRandom.current().nextInt(1,101), productType);
            log.info("order: {}", order);
            return MessageBuilder.withPayload(order).setHeader(KafkaHeaders.KEY, id).build();
        };
    }
}
