package com.saurabh.playground.sec15.dto;

public record TransferRequest(String fromAccount,
                              String toAccount,
                              Integer amount) {
}
