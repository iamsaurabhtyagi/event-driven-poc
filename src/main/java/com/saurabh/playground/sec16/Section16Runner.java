package com.saurabh.playground.sec16;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

public class Section16Runner {
    @SpringBootApplication(scanBasePackages = "com.saurabh.playground.${section}.consumer")
    public static class DigitalDeliveryConsumer {
        public static void main(String[] args) {
            SpringApplication.run(Section16Runner.DigitalDeliveryConsumer.class,
                    "--section=sec16",
                    "--config=01-digital-consumer");
        }
    }

    @SpringBootApplication(scanBasePackages = "com.saurabh.playground.${section}.consumer")
    public static class PhysicalDeliveryConsumer {
        public static void main(String[] args) {
            SpringApplication.run(Section16Runner.PhysicalDeliveryConsumer.class,
                    "--section=sec16",
                    "--config=02-physical-consumer");
        }
    }

    @SpringBootApplication(scanBasePackages = "com.saurabh.playground.${section}.processor")
    public static class Processor {
        public static void main(String[] args) {
            SpringApplication.run(Section16Runner.Processor.class,
                    "--section=sec16",
                    "--config=03-processor");
        }
    }

    @SpringBootApplication(scanBasePackages = "com.saurabh.playground.${section}.producer")
    public static class Producer {
        public static void main(String[] args) {
            SpringApplication.run(Section16Runner.Producer.class,
                    "--section=sec16",
                    "--config=04-producer");
        }
    }
}
