package com.example.rabbitmqdemo.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.context.annotation.Bean;

@Configuration
public class RabbitConfig {
    // Queue neve
    public static final String QUEUE_NAME = "demo-queue";

    // Exchange neve
    public static final String EXCHANGE_NAME = "demo-exchange";

    // Routing key
    public static final String ROUTING_KEY = "demo.key";

    public static final String USER_QUEUE = "user-queue";
    public static final String USER_ROUTING_KEY = "user.key";

    // Queue beállítása
    @Bean
    public Queue queue() {
        return new Queue(QUEUE_NAME, false); // nem tartós (nem megmarad újraindítás után)
    }

    @Bean
    public Queue userQueue() {
        return new Queue(USER_QUEUE, false); // nem tartós (nem megmarad újraindítás után)
    }

    // Exchange beállítása
    @Bean
    public DirectExchange exchange() {
        return new DirectExchange(EXCHANGE_NAME);
    }

    // Binding a Queue és az Exchange között
    @Bean
    public Binding binding(Queue queue, DirectExchange exchange) {
        return BindingBuilder.bind(queue).to(exchange).with(ROUTING_KEY);
    }

    @Bean
    public Binding userBinding(Queue queue, DirectExchange exchange) {
        return BindingBuilder.bind(queue).to(exchange).with(USER_ROUTING_KEY);
    }
}
