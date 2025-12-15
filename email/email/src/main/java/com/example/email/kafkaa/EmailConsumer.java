package com.example.email.kafkaa;

import com.example.base.entity.OrderEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

public class EmailConsumer {
    private static final Logger LOGGER= LoggerFactory.getLogger(EmailConsumer.class);
    @KafkaListener(topics="${spring.kafka.topic.name}",groupId = "${spring.kafka.consumer.group-id}")
    public void consume(OrderEvent orderEvent){
        LOGGER.info("Email Order Event: {}"+orderEvent.toString());


    }
}



