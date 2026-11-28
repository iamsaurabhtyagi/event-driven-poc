package com.saurabh.playground.sec15.dto;

public record TransactionRequest(String account,
                                 Integer amount,
                                 TransactionType type) {
}
