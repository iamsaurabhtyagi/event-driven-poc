package com.saurabh.playground.sec1602;


import com.saurabh.playground.sec16.Section16Runner;
import com.saurabh.playground.sec16.dto.PhysicalDelivery;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;
import org.springframework.messaging.support.MessageBuilder;
import org.testcontainers.shaded.org.awaitility.Awaitility;

import java.time.Duration;

@ExtendWith(OutputCaptureExtension.class)
@SpringBootTest(
        classes = Section16Runner.PhysicalDeliveryConsumer.class,
        properties = {
                "section=sec16",
                "config=02-physical-consumer"
        }
)
public class PhysicalConsumerTest extends AbstractTest {

    @Test
    public void physicalConsumer(CapturedOutput output) {
        var physicalDelivery = new PhysicalDelivery(1, "Begrajpur", "Bijnor");
        var message = MessageBuilder.withPayload(physicalDelivery).build();

        this.streamBridge.send(PHYSICAL_DELIVERY, message);
        Awaitility.await()
                .atMost(Duration.ofSeconds(5))
                .untilAsserted(() -> Assertions.assertTrue(output.getOut().contains("received: " + physicalDelivery)));
    }
}
