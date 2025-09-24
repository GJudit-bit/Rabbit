package com.example.rabbitmqdemo.controller;

import com.example.rabbitmqdemo.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.rabbitmqdemo.producer.MessageProducer;

@RestController
public class MessageController {

    @Autowired
    private MessageProducer producer;

    // Üzenet küldése POST metódussal
    @PostMapping("/api/messages")
    public ResponseEntity<String> sendMessage(@RequestBody String message) {
        producer.sendMessage(message);
        return ResponseEntity.ok("Üzenet elküldve RabbitMQ-ra.");
    }

    @PostMapping("/api/users")
    public ResponseEntity<String> sendUser(@RequestBody User user) {
        producer.sendUser(user);
        return ResponseEntity.ok("User elküldve RabbitMQ-ra.");
    }
}
