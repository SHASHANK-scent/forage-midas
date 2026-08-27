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
public class TaskFourTests {
    static final Logger logger = LoggerFactory.getLogger(TaskFourTests.class);

    @Autowired
    private TransactionStreamer transactionStreamer;

    @Autowired
    private UserPopulator userPopulator;

    @Test
    void task_four_verifier() throws InterruptedException {
        userPopulator.populate();
        transactionStreamer.stream("/test_data/alskdjfh.fhdjsk");
        Thread.sleep(2000);

        TaskLog.banner(logger,
                "use your debugger to find out what wilbur's balance is after all transactions are processed",
                "kill this test once you find the answer");
        TaskLog.heartbeatUntilKilled(logger);
    }
}
