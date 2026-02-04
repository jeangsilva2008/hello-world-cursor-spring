package com.example.helloworld.producer

import org.slf4j.LoggerFactory
import org.springframework.kafka.core.KafkaTemplate
import org.springframework.kafka.support.SendResult
import org.springframework.stereotype.Service
import java.util.concurrent.CompletableFuture

@Service
class KafkaProducer(
    private val kafkaTemplate: KafkaTemplate<String, String>
) {
    private val logger = LoggerFactory.getLogger(KafkaProducer::class.java)

    fun sendMessage(topic: String, message: String) {
        val future: CompletableFuture<SendResult<String, String>> = 
            kafkaTemplate.send(topic, message)
        
        future.whenComplete { result, exception ->
            if (exception == null) {
                logger.info("Mensagem enviada com sucesso: [{}] com offset=[{}]", 
                    message, result?.recordMetadata?.offset())
            } else {
                logger.error("Falha ao enviar mensagem: [{}] devido a: {}", 
                    message, exception.message)
            }
        }
    }
}
