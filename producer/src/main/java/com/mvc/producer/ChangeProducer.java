package com.mvc.producer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.beans.EventHandler;

@Service
public class ChangeProducer {

  //  @Value("${spring.kafka.name.topic}")
    String topicName="topic1";

    private static final Logger logger= LoggerFactory.getLogger(ChangeProducer.class);

    final private KafkaTemplate<String,String> kafkaTemplate;


    public ChangeProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Scheduled(fixedDelay = 3000)
    public void sendMessage(){
        String message = "Sample data"+System.currentTimeMillis();  // Replace with actual data, e.g., from EventSource
        kafkaTemplate.send(topicName, message);
        logger.info("Message sent to topic '{}': {}", topicName, message);
    }
}
