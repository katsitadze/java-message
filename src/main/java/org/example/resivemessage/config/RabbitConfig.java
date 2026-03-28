package org.example.resivemessage.config;
import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    public static final String QUEUE = "order_queue";

    @Bean
    public Queue queue() {
        return new Queue(QUEUE);
    }
}