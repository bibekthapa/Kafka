package com.testkafka.kafkabasics;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

    @KafkaListener(topics = "${topic.name:test_topic}",groupId = "my-group")
    public void listen (String message){
        System.out.println("Recieved message : " + message);
        if(message.contains("fail")){
            throw new RuntimeException("Simulated failure");
        }
    }

    @KafkaListener(topics = "test-topic.DLT" , groupId = "dlt-group")
    public void handleDLT(String message){
        System.out.println("Handling DLT :" + message);
    }
    
}
