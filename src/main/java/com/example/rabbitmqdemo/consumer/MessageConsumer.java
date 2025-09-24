package com.example.rabbitmqdemo.consumer;

import com.example.rabbitmqdemo.model.User;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import com.example.rabbitmqdemo.config.RabbitConfig;

@Service
public class MessageConsumer {

    // A @RabbitListener figyeli a RabbitMQ-ból érkező üzeneteket a megadott queue-ra
    @RabbitListener(queues = RabbitConfig.QUEUE_NAME)
    public void receive(String message) {
        System.out.println("Üzenet fogadva RabbitMQ-ból: " + message);
    }

    @RabbitListener(queues = RabbitConfig.USER_QUEUE)
    public void receiveUser(User user) {
        System.out.println("User érkezett: " + user.getName() + ", kor: " + user.getAge());
    }
}
