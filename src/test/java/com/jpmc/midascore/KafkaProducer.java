package com.jpmc.midascore;

import com.jpmc.midascore.foundation.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class KafkaProducer {
    private static final Logger logger = LoggerFactory.getLogger(KafkaProducer.class);

    private final String topic;
    private final KafkaTemplate<String, Transaction> kafkaTemplate;

    public KafkaProducer(@Value("${general.kafka-topic}") String topic, KafkaTemplate<String, Transaction> kafkaTemplate) {
        this.topic = topic;
        this.kafkaTemplate = kafkaTemplate;
    }

    public void send(String transactionLine) {
        Transaction transaction = parse(transactionLine);
        kafkaTemplate.send(topic, transaction).whenComplete((result, exception) -> {
            if (exception != null) {
                logger.error("Failed to publish {} to topic {}", transaction, topic, exception);
            }
        });
    }

    private Transaction parse(String transactionLine) {
        if (transactionLine == null || transactionLine.isBlank()) {
            throw new IllegalArgumentException("Transaction line must not be blank");
        }
        String[] transactionData = transactionLine.split(", ");
        if (transactionData.length != 3) {
            throw new IllegalArgumentException(
                    "Expected 'senderId, recipientId, amount' but got: " + transactionLine);
        }
        try {
            return new Transaction(
                    Long.parseLong(transactionData[0].trim()),
                    Long.parseLong(transactionData[1].trim()),
                    Float.parseFloat(transactionData[2].trim()));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Malformed transaction line: " + transactionLine, e);
        }
    }
}
