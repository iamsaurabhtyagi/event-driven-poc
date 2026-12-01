package com.saurabh.playground.sec1601;

import com.saurabh.playground.sec16.Section16Runner;
import com.saurabh.playground.sec16.dto.PhysicalDelivery;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;
import org.springframework.messaging.support.MessageBuilder;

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

        var physicalDelivery = new PhysicalDelivery(2, "123 main road", "bijnor");
        var message = MessageBuilder.withPayload(physicalDelivery).build();
        this.inputDestination.send(message, PHYSICAL_DELIVERY);
        Assertions.assertTrue(output.getOut().contains("received: "+physicalDelivery));
    }
}
