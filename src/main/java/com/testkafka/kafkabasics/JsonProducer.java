package com.testkafka.kafkabasics;

import java.util.Properties;

import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.Producer;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.common.serialization.StringSerializer;

import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonProducer {

    public static final String TOPIC = "test-topic";

    public static void main(String[] args) throws Exception {
        Properties props = new Properties();
        props.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
        props.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class.getName());
        props.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, StringSerializer.class.getName());

        Producer<String, String> producer = new KafkaProducer<>(props);
        ObjectMapper mapper = new ObjectMapper();

        for (int i = 0; i < 1000000000; i++) {
            // Create user object
            User user = new User("user" + i, "User " + i, 20 + i);

            // Serialize user to JSON string
            String jsonValue = mapper.writeValueAsString(user);

            // Use user id as key (this will affect partitioning)
            ProducerRecord<String, String> record = new ProducerRecord<>(TOPIC, user.getId(), jsonValue);

            // Send asynchronously
            producer.send(record, (metadata, exception) -> {
                if (exception == null) {
                    System.out.printf("Sent record with key=%s to partition=%d offset=%d%n",
                            record.key(), metadata.partition(), metadata.offset());
                } else {
                    exception.printStackTrace();
                }
            });
        }

        producer.flush();
        producer.close();
    }
}

    
    

