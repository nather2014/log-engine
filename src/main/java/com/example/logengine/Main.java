package com.example.logengine;

import com.example.logengine.parser.LogParser;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

public class Main {
  public static void main(String[] args) throws IOException {
    LogParser parser = new LogParser();
    Path path = Path.of("data/logs.txt");
    Stream<String> lines = Files.lines(path);
    lines.map(parser::parse).forEach(System.out::println);
    System.out.println("hello");
    }
  }
