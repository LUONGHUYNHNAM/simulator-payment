package com.example.kafka_demo.controller;

import com.example.kafka_demo.services.DemoProducerService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/kafka")
@RequiredArgsConstructor
public class DemoProducerController {

    private final DemoProducerService demoProducerService;

    @PostMapping("/send")
    public String send(@RequestParam String msg) throws Exception {
        demoProducerService.sendMessage(msg);
        return "Message sent: " + msg;
    }
}
