package com.example.kafka_demo.services;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DemoComsueService {
    
    @KafkaListener(topics = "demo-events", groupId = "demo-group")
    public void consume (String msg ) {

        System.out.println("Received message: " + msg);
    }

}
