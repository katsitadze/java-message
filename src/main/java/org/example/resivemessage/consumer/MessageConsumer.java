package org.example.resivemessage.consumer;

import org.example.resivemessage.dto.OrderMessage;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class MessageConsumer {

    @RabbitListener(queues = "order_queue")
    public void receive(OrderMessage message) {
        System.out.println("Received: " + message);
    }
}
