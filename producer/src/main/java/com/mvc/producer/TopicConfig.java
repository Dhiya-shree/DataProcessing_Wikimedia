package com.mvc.producer;

import org.apache.kafka.clients.admin.NewTopic;
import org.apache.kafka.common.internals.Topic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class TopicConfig {

  //  @Value("${spring.kafka.name-topic}")
    private String topicName="topic1";

    @Bean
    public NewTopic topic() {
        return TopicBuilder.name(topicName)
                .build();
    };
}
