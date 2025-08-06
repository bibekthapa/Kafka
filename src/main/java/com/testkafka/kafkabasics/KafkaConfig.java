package com.testkafka.kafkabasics;

import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.listener.DefaultErrorHandler;
import org.springframework.util.backoff.FixedBackOff;

@Configuration
public class KafkaConfig {
    


   @Bean
   public DefaultErrorHandler errorHandler(KafkaTemplate<String,String> kafkaTemplate){
    FixedBackOff backOff = new FixedBackOff(1000l, 2);
    DefaultErrorHandler errorHandler = new DefaultErrorHandler(
    (record , exception) -> {
        String dltTopic = record.topic() + ".DLT";
        kafkaTemplate.send(dltTopic, (String)record.key(), (String) record.value());
        System.out.println("Sent to DLT" + record.value());

    },backOff   );
    errorHandler.addNotRetryableExceptions(RuntimeException.class);
    return errorHandler;
}

@Bean
    public ConcurrentKafkaListenerContainerFactory<String, String> kafkaListenerContainerFactory(
            ConsumerFactory<String, String> consumerFactory,
            DefaultErrorHandler errorHandler) {
        ConcurrentKafkaListenerContainerFactory<String, String> factory =
                new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(consumerFactory);
        factory.setCommonErrorHandler(errorHandler);
        return factory;
    }


}
