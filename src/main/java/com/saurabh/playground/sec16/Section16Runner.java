package com.saurabh.playground.sec16;

import com.saurabh.playground.sec08.Section08Runner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

public class Section16Runner {
    @SpringBootApplication(scanBasePackages = "com.saurabh.playground.${section}.consumer")
    public static class DigitalDeliveryConsumer {
        public static void main(String[] args) {
            SpringApplication.run(Section08Runner.DigitalDeliveryConsumer.class,
                    "--section=sec08",
                    "--config=01-digital-consumer");
        }
    }

    @SpringBootApplication(scanBasePackages = "com.saurabh.playground.${section}.consumer")
    public static class PhysicalDeliveryConsumer {
        public static void main(String[] args) {
            SpringApplication.run(Section08Runner.PhysicalDeliveryConsumer.class,
                    "--section=sec08",
                    "--config=02-physical-consumer");
        }
    }

    @SpringBootApplication(scanBasePackages = "com.saurabh.playground.${section}.processor")
    public static class Processor {
        public static void main(String[] args) {
            SpringApplication.run(Section08Runner.Processor.class,
                    "--section=sec08",
                    "--config=03-processor");
        }
    }

    @SpringBootApplication(scanBasePackages = "com.saurabh.playground.${section}.producer")
    public static class Producer {
        public static void main(String[] args) {
            SpringApplication.run(Section08Runner.Producer.class,
                    "--section=sec08",
                    "--config=04-producer");
        }
    }
}
