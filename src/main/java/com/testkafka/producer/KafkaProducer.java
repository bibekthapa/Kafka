package com.testkafka.producer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.avro.User;
import com.testkafka.dto.UserDTO;

@RestController
public class KafkaProducer {

@Autowired
private KafkaTemplate<String, User> kafkaTemplate;

@PostMapping("/send")
public ResponseEntity<String> send(@RequestBody UserDTO dto) {
    User user = new User(dto.getApplicationId(), dto.getName(), dto.getBenefitType());
    kafkaTemplate.send("user-topic", user);
    return ResponseEntity.ok("Sent");
}

    
    
}
