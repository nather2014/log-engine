package com.example.logengine.model;

public class LogEntry {

  private String level;
  private String message;

  public LogEntry(String level, String message) {
    this.level = level;
    this.message = message;
  }

  @Override
  public String toString() {
    return "LogEntry [level=" + level + ", message=" + message + "]";
  }

}
