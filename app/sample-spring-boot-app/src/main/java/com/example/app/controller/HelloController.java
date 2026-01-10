package com.example.app.controller;

import com.example.app.service.KafkaProducerService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HelloController {

    private final KafkaProducerService kafkaProducerService;

    public HelloController(KafkaProducerService kafkaProducerService) {
        this.kafkaProducerService = kafkaProducerService;
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello DevOps – App is running!";
    }

    @GetMapping("/kafka-test")
    public String sendKafkaMessage() {
        kafkaProducerService.sendMessage("test-topic", "Hello Kafka from Spring Boot!");
        return "Kafka message sent successfully";
    }
}

