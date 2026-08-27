package com.jpmc.midascore;

import com.jpmc.midascore.component.DatabaseConduit;
import com.jpmc.midascore.entity.UserRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class UserPopulator {
    @Autowired
    private FileLoader fileLoader;

    @Autowired
    private DatabaseConduit databaseConduit;

    public void populate() {
        String[] userLines = fileLoader.loadStrings("/test_data/lkjhgfdsa.hjkl");
        for (String userLine : userLines) {
            databaseConduit.save(parse(userLine));
        }
    }

    private UserRecord parse(String userLine) {
        if (userLine == null || userLine.isBlank()) {
            throw new IllegalArgumentException("User line must not be blank");
        }
        String[] userData = userLine.split(", ");
        if (userData.length != 2) {
            throw new IllegalArgumentException("Expected 'name, balance' but got: " + userLine);
        }
        try {
            return new UserRecord(userData[0].trim(), Float.parseFloat(userData[1].trim()));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Malformed user line: " + userLine, e);
        }
    }
}
