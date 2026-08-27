package com.jpmc.midascore;

import org.slf4j.Logger;

final class TaskLog {
    private static final String SEPARATOR = "----------------------------------------------------------";
    private static final String BEGIN_DENOTATION = "---begin output ---";
    private static final String END_DENOTATION = "---end output ---";
    private static final int SEPARATOR_COUNT = 3;
    private static final long HEARTBEAT_MILLIS = 20000;

    private TaskLog() {
    }

    static void banner(Logger logger, String... messages) {
        for (int i = 0; i < SEPARATOR_COUNT; i++) {
            logger.info(SEPARATOR);
        }
        for (String message : messages) {
            logger.info(message);
        }
    }

    static void denotedOutput(Logger logger, String body) {
        logger.info("\n" + BEGIN_DENOTATION + "\n" + body + "\n" + END_DENOTATION);
    }

    static void heartbeatUntilKilled(Logger logger) throws InterruptedException {
        while (true) {
            Thread.sleep(HEARTBEAT_MILLIS);
            logger.info("...");
        }
    }
}
