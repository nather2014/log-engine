package com.example.logengine.parser;

import com.example.logengine.model.LogEntry;

public class LogParser {

    public LogEntry parse(String string) {
        // Simple parsing logic for demonstration
        String[] parts = string.split(" ", 4);
        if (parts.length < 4) {
            throw new IllegalArgumentException("Invalid log format");
        }
        String level = parts[2];
        String message = parts[3];
        return new LogEntry(level, message);
    }

}
