package com.saurabh.playground.sec15;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Section15Runner {

    public static void main(String[] args) {
        SpringApplication.run(Section15Runner.class,
                "--section=sec15",
                "--config=01-processor");
    }
}
