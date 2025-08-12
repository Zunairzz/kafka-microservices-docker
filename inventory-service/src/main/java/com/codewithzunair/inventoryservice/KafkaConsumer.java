package com.codewithzunair.inventoryservice;


import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumer {

    @KafkaListener(topics = "orders-topic", groupId = "inventory-group")
    public void consume(String message) {
        System.out.println("📦 Inventory updated for order: " + message);
    }
}
