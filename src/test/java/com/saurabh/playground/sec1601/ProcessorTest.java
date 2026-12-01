package com.saurabh.playground.sec1601;

import com.saurabh.playground.sec16.Section16Runner;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(
        classes = Section16Runner.Processor.class,
        properties = {
                "section=sec16",
                "config=03-processor"
        }
)
public class ProcessorTest extends AbstractTest {

    @Test
    public void digitalOrder() {

    }

    @Test
    public void physicalOrder() {

    }
}
