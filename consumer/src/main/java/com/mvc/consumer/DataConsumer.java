package com.mvc.consumer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class DataConsumer {

    private static final Logger logger= LoggerFactory.getLogger(DataConsumer.class);

    private final DataRepo repo;

    public DataConsumer(DataRepo repo) {
        this.repo = repo;
    }

    @Value("${spring.kafka.topic.name}")
    private String topicName;

    @KafkaListener(topics = "${spring.kafka.topic.name}",groupId ="group1")
    public void consumeData(String data){
        logger.info("Consumed data: {}",data);
        repo.save(new Data(data));
    }
}
