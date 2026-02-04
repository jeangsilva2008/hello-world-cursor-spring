package com.example.helloworld.consumer

import org.slf4j.LoggerFactory
import org.springframework.kafka.annotation.KafkaListener
import org.springframework.stereotype.Service

@Service
class KafkaConsumer {
    private val logger = LoggerFactory.getLogger(KafkaConsumer::class.java)

    @KafkaListener(topics = ["hello.world"], groupId = "hello-world-group")
    fun consume(message: String) {
        logger.info("Mensagem recebida: {}", message)
    }
}
