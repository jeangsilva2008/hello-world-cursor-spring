package com.example.helloworld.config

import org.apache.kafka.clients.admin.NewTopic
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.kafka.config.TopicBuilder

@Configuration
class KafkaConfig {

    @Bean
    fun helloWorldTopic(): NewTopic {
        return TopicBuilder.name("hello.world")
            .partitions(3)
            .replicas(1)
            .build()
    }
}
