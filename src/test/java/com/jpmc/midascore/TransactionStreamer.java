package com.jpmc.midascore;

import org.springframework.stereotype.Component;

@Component
public class TransactionStreamer {
    private final FileLoader fileLoader;
    private final KafkaProducer kafkaProducer;

    public TransactionStreamer(FileLoader fileLoader, KafkaProducer kafkaProducer) {
        this.fileLoader = fileLoader;
        this.kafkaProducer = kafkaProducer;
    }

    public void stream(String path) {
        for (String transactionLine : fileLoader.loadStrings(path)) {
            kafkaProducer.send(transactionLine);
        }
    }
}
