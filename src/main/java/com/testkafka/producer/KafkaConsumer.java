package com.testkafka.producer;

import org.springframework.kafka.annotation.KafkaListener;

import com.example.avro.User;

public class KafkaConsumer {
    
    @KafkaListener(topics = "user-topic", groupId = "my-group")
    public void consume(User user) {
        System.out.println("Received Avro message: " + user);
    }
        
}
