package com.example.helloworld.controller

import com.example.helloworld.producer.KafkaProducer
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api")
class MessageController(
    private val kafkaProducer: KafkaProducer
) {

    @PostMapping("/publish")
    fun publishMessage(@RequestBody messageRequest: MessageRequest): ResponseEntity<Map<String, String>> {
        kafkaProducer.sendMessage("hello.world", messageRequest.message)
        return ResponseEntity.ok(mapOf(
            "status" to "success",
            "message" to "Mensagem enviada para o Kafka: ${messageRequest.message}"
        ))
    }
}

data class MessageRequest(
    val message: String
)
