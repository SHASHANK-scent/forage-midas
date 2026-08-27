package com.jpmc.midascore;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.kafka.test.context.EmbeddedKafka;
import org.springframework.test.annotation.DirtiesContext;

@SpringBootTest
@DirtiesContext
@EmbeddedKafka(partitions = 1, brokerProperties = {"listeners=PLAINTEXT://localhost:9092", "port=9092"})
class TaskTwoTests {
    static final Logger logger = LoggerFactory.getLogger(TaskTwoTests.class);

    @Autowired
    private TransactionStreamer transactionStreamer;

    @Test
    void task_two_verifier() throws InterruptedException {
        transactionStreamer.stream("/test_data/poiuytrewq.uiop");
        Thread.sleep(2000);
        TaskLog.banner(logger,
                "use your debugger to watch for incoming transactions",
                "kill this test once you find the answer");
        TaskLog.heartbeatUntilKilled(logger);
    }

}
