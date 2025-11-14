package com.example.demo.config;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component
public class TransactionListener {

    private static final Logger logger = LoggerFactory.getLogger(TransactionListener.class);

    @KafkaListener(topics = "transactions", groupId = "transaction-group")
    public void consume(ConsumerRecord<String, String> record) {
        try {
            logger.info("Consumed transaction -> Key: {}, Value: {}",
                    record.key(), record.value());

        } catch (Exception e) {
            logger.error("Error processing record: {}", record, e);
        }
    }
}

