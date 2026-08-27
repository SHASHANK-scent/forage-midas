package com.jpmc.midascore;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class TaskOneTests {
    static final Logger logger = LoggerFactory.getLogger(TaskOneTests.class);

    @Test
    void task_one_verifier() throws InterruptedException {
        Thread.sleep(2000);
        TaskLog.banner(logger,
                "Congrats! It looks like your application booted without issue",
                "submit the following output to complete the task (include begin and end output denotations)");
        StringBuilder output = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            output.append((int) Math.floor(Math.pow(i, i)));
        }
        TaskLog.denotedOutput(logger, output.toString());

    }

}
