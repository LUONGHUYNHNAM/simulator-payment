package com.example.kafka_demo.services;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DemoProducerService {
    private final KafkaTemplate<String, String> kafkaTemplate;

    public void sendMessage(String msg) throws Exception {
        kafkaTemplate.send("demo-events", msg);
        System.out.println("msg : " + msg);
    }

}
