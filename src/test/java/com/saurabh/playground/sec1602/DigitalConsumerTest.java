package com.saurabh.playground.sec1602;

import com.saurabh.playground.sec16.Section16Runner;
import com.saurabh.playground.sec16.dto.DigitalDelivery;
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
        classes = Section16Runner.DigitalDeliveryConsumer.class,
        properties = {
                "section=sec16",
                "config=01-digital-consumer"
        }
)
public class DigitalConsumerTest extends AbstractTest {

    @Test
    public void digitalConsumer(CapturedOutput output) {
        var digitalDelivery = new DigitalDelivery(1, "abc@gmail.com");
        var message = MessageBuilder.withPayload(digitalDelivery).build();

        this.streamBridge.send(DIGITAL_DELIVERY, message);

        Awaitility.await()
                .atMost(Duration.ofSeconds(5))
                .untilAsserted(() -> Assertions.assertTrue(output.getOut().contains("received: "+digitalDelivery)));

    }
}
