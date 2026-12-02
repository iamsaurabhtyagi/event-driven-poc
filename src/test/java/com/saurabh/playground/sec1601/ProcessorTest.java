package com.saurabh.playground.sec1601;

import com.saurabh.playground.sec16.Section16Runner;
import com.saurabh.playground.sec16.dto.DigitalDelivery;
import com.saurabh.playground.sec16.dto.Order;
import com.saurabh.playground.sec16.dto.PhysicalDelivery;
import com.saurabh.playground.sec16.dto.ProductType;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;
import org.springframework.messaging.support.MessageBuilder;

import java.util.concurrent.ThreadLocalRandom;

@SpringBootTest(
        classes = Section16Runner.Processor.class,
        properties = {
                "section=sec16",
                "config=03-processor"
        }
)
@ExtendWith(OutputCaptureExtension.class)
public class ProcessorTest extends AbstractTest {

    @Test
    public void digitalOrder(CapturedOutput output) {
        var order = new Order(1, 1, ThreadLocalRandom.current().nextInt(1,101), ProductType.DIGITAL);
        var message = MessageBuilder.withPayload(order).build();
        this.inputDestination.send(message, ORDER_EVENTS);
        Assertions.assertTrue(output.getOut().contains("order: "+order));

        var receiveMessage = this.receive(DIGITAL_DELIVERY, DigitalDelivery.class);
        Assertions.assertNotNull(receiveMessage);
        Assertions.assertEquals(order.id(), receiveMessage.getPayload().id());
    }

    @Test
    public void physicalOrder(CapturedOutput output) {
        var order = new Order(1, 1, ThreadLocalRandom.current().nextInt(1,101), ProductType.PHYSICAL);
        var message = MessageBuilder.withPayload(order).build();
        this.inputDestination.send(message, ORDER_EVENTS);
        Assertions.assertTrue(output.getOut().contains("order: "+order));

        var receiveMessage = this.receive(PHYSICAL_DELIVERY, PhysicalDelivery.class);
        Assertions.assertNotNull(receiveMessage);
        Assertions.assertEquals(order.id(), receiveMessage.getPayload().orderId());
    }
}
