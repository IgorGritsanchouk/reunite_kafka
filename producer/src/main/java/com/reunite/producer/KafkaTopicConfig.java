package com.reunite.producer;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaTopicConfig {

    @Bean
    public NewTopic createNewTopic(){
        // topic name. number of partitions. and number of replicas
        return new NewTopic("reunite-topic-new", 3, (short) 1);
    }

    @Bean
    public NewTopic createRiderStatusTopic(){
        // topic name. number of partitions. and number of replicas
        return new NewTopic("rider-status-topic", 2, (short) 1);
    }
}
