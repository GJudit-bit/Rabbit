package com.example.rabbitmqdemo.producer;

import com.example.rabbitmqdemo.model.User;
import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.rabbitmqdemo.config.RabbitConfig;

@Service
public class MessageProducer {

    @Autowired
    private AmqpTemplate amqpTemplate;

    // Üzenet küldése
    public void sendMessage(String message) {
        amqpTemplate.convertAndSend(
                RabbitConfig.EXCHANGE_NAME,  // Exchange
                RabbitConfig.ROUTING_KEY,    // Routing key
                message                     // Üzenet
        );
        System.out.println("Üzenet elküldve: " + message);
    }

    public void sendUser(User user) {
        amqpTemplate.convertAndSend(
                RabbitConfig.EXCHANGE_NAME,
                RabbitConfig.USER_ROUTING_KEY,
                user
        );
        System.out.println("User elküldve: " + user.getName());
    }
}
