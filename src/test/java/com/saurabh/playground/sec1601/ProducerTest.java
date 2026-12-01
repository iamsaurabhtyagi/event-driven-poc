package com.saurabh.playground.sec1601;

import com.saurabh.playground.sec16.Section16Runner;
import com.saurabh.playground.sec16.dto.Order;
import com.saurabh.playground.sec16.dto.ProductType;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.kafka.support.KafkaHeaders;

@SpringBootTest(
        classes = Section16Runner.Producer.class,
        properties = {
                "section=sec16",
                "config=04-producer"
        }
)
public class ProducerTest extends AbstractTest {

    @Test
    public void orderProducer() {
        var message1 = this.receive(ORDER_EVENTS, Order.class);
        var message2 = this.receive(ORDER_EVENTS, Order.class);

        Assertions.assertEquals(1, message1.getHeaders().get(KafkaHeaders.KEY, Integer.class));
        Assertions.assertEquals(1, message1.getPayload().id());
        Assertions.assertEquals(ProductType.DIGITAL, message1.getPayload().productType());

        Assertions.assertEquals(2, message2.getHeaders().get(KafkaHeaders.KEY, Integer.class));
        Assertions.assertEquals(2, message2.getPayload().id());
        Assertions.assertEquals(ProductType.PHYSICAL, message2.getPayload().productType());
    }
}
