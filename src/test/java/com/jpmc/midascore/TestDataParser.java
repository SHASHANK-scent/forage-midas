package com.jpmc.midascore;

import com.jpmc.midascore.entity.UserRecord;
import com.jpmc.midascore.foundation.Transaction;

final class TestDataParser {
    private static final String DELIMITER = ", ";

    private TestDataParser() {
    }

    static Transaction parseTransaction(String transactionLine) {
        String[] fields = transactionLine.split(DELIMITER);
        return new Transaction(Long.parseLong(fields[0]), Long.parseLong(fields[1]), Float.parseFloat(fields[2]));
    }

    static UserRecord parseUser(String userLine) {
        String[] fields = userLine.split(DELIMITER);
        return new UserRecord(fields[0], Float.parseFloat(fields[1]));
    }
}
