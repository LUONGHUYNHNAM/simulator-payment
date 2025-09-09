package com.simulator.order_service.consumer;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.simulator.order_service.repository.OrderRepository;
import com.simulator.order_service.service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.java.Log;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Log
public class OrderConsumer {

    private final OrderService orderService;

    @KafkaListener(topics = "${app.kafka.topics.payment}", groupId = "order-group")
    public void consumePaymentEvent(String message) {
        log.info("Received Payment Event: " + message);

        try {
            ObjectMapper objectMapper = new ObjectMapper();
            JsonNode node = objectMapper.readTree(message);

            Long id = node.get("id").asLong();
            String status = node.get("status").asText();

            if (status.equalsIgnoreCase("SUCCESS")) {
                orderService.updateOrder(id, status);
            } else {
                orderService.updateOrder(id, "FAILED");
            }
        } catch (Exception e) {
            log.warning(e.getMessage());
        }
    }

}
