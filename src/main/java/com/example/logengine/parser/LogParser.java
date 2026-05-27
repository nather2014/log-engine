package com.example.logengine.parser;

import com.example.logengine.model.LogEntry;

public class LogParser {

    public LogEntry parse(String string) {
        String[] parts = string.split(" ", 2);
        if (parts.length < 2) {
            throw new IllegalArgumentException("Invalid log format");
        }
        String level = parts[0];
        String message = parts[1];
        return new LogEntry(level, message);
    }

}
