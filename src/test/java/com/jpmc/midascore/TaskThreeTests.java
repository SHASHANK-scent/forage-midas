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
public class TaskThreeTests {
    static final Logger logger = LoggerFactory.getLogger(TaskThreeTests.class);

    @Autowired
    private TransactionStreamer transactionStreamer;

    @Autowired
    private UserPopulator userPopulator;

    @Test
    void task_three_verifier() throws InterruptedException {
        userPopulator.populate();
        transactionStreamer.stream("/test_data/mnbvcxz.vbnm");
        Thread.sleep(2000);

        TaskLog.banner(logger,
                "use your debugger to find out what waldorf's balance is after all transactions are processed",
                "kill this test once you find the answer");
        TaskLog.heartbeatUntilKilled(logger);
    }
}
