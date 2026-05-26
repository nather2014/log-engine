package com.example.logengine;

import com.example.logengine.parser.LogParser;
import com.example.logengine.model.LogEntry;

public class Main {
  public static void main(String[] args) {
    LogParser parser = new LogParser();
    LogEntry entry = parser.parse("2024-06-01 12:00:00 INFO User logged in");
    System.out.println(entry);
  }
}
