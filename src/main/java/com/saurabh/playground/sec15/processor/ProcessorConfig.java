package com.saurabh.playground.sec15.processor;

import com.saurabh.playground.sec15.dto.TransactionRequest;
import com.saurabh.playground.sec15.dto.TransactionType;
import com.saurabh.playground.sec15.dto.TransferRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;

import java.time.Duration;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Consumer;

@Configuration
public class ProcessorConfig {
    private static final Logger log = LoggerFactory.getLogger(ProcessorConfig.class);

    private static final String TRANSACTION_REQUEST_OUT = "transaction-request-out";
    private final StreamBridge streamBridge;

    public ProcessorConfig(StreamBridge streamBridge) {
        this.streamBridge = streamBridge;
    }

    @Bean
    public Consumer<Message<TransferRequest>> processor() {
        return message -> {
            var messageKey = message.getHeaders().get(KafkaHeaders.RECEIVED_KEY, String.class);
            var messageTransfer = message.getPayload();
            switch (messageKey) {
                case "1" -> this.handleTransferRequest(messageTransfer, noop(), noop());
                case "2" -> this.handleTransferRequest(messageTransfer, noop(), simulateFailure(100));
                case "3" -> this.handleTransferRequest(messageTransfer, simulateFailure(30), simulateFailure(30));
                case null, default -> throw new IllegalArgumentException("Invalid Key");
            }
        };
    }

    private void handleTransferRequest(TransferRequest request, Runnable runnable1, Runnable runnable2) {
        var creditRequest = new TransactionRequest(request.toAccount(), request.amount(), TransactionType.CREDIT);
        var debitRequest = new TransactionRequest(request.fromAccount(), request.amount(), TransactionType.DEBIT);

        this.streamBridge.send(TRANSACTION_REQUEST_OUT, creditRequest);
        this.runWithDelay(runnable1);

        this.streamBridge.send(TRANSACTION_REQUEST_OUT, debitRequest);
        this.runWithDelay(runnable2);
    }

    private static Runnable noop() {
        return () -> {};
    }

    private static Runnable simulateFailure(int failurePercentage) {
        return () -> {
            if(ThreadLocalRandom.current().nextInt(1,101) <= failurePercentage) {
                throw new RuntimeException("oops");
            }
        };
    }

    private void runWithDelay(Runnable runnable) {
        try {
            Thread.sleep(Duration.ofSeconds(3));
            runnable.run();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
