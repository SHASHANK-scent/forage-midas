package com.jpmc.midascore;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.kafka.test.context.EmbeddedKafka;
import org.springframework.test.annotation.DirtiesContext;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
@DirtiesContext
@EmbeddedKafka(partitions = 1, brokerProperties = {"listeners=PLAINTEXT://localhost:9092", "port=9092"})
public class TaskFiveTests {
    static final Logger logger = LoggerFactory.getLogger(TaskFiveTests.class);

    @Autowired
    private TransactionStreamer transactionStreamer;

    @Autowired
    private UserPopulator userPopulator;

    @Autowired
    private BalanceQuerier balanceQuerier;


    @Test
    void task_five_verifier() throws InterruptedException {
        userPopulator.populate();
        transactionStreamer.stream("/test_data/rueiwoqp.tyruei");
        Thread.sleep(2000);

        TaskLog.banner(logger, "submit the following output to complete the task (include begin and end output denotations)");
        StringBuilder output = new StringBuilder();
        for (int i = 0; i < 13; i++) {
            if (i > 0) {
                output.append("\n");
            }
            output.append(balanceQuerier.query((long) i).toString());
        }
        TaskLog.denotedOutput(logger, output.toString());
    }
}
