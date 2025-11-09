package com.farming.assistant;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class SmartAgriAssistantApplication {
    public static void main(String[] args) {
        SpringApplication.run(SmartAgriAssistantApplication.class, args);
    }
}