package net.xylo04.aoc2026;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class Day02 {

  private static final String SEQUENCE = "roygbv";

  public static void main(String[] args) throws IOException {
    try (InputStream input = Day02.class.getResourceAsStream("/day02-input.txt")) {
      if (input == null) {
        throw new IllegalStateException("Missing resource: day02-input.txt");
      }

      List<String> lines =
          new String(input.readAllBytes(), StandardCharsets.UTF_8).lines().toList();
      String path = lines.get(0);
      System.out.println("Distance: " + new Day02().distance(path));
    }
  }

  public Integer distance(String path) {
    int distance = 0;
    for (int i = 0; i < path.length(); i++) {
      distance++;
      char currentLoc = SEQUENCE.charAt(distance % SEQUENCE.length());
      char targetLoc = path.charAt(i);
      while (currentLoc != targetLoc) {
        distance++;
        currentLoc = SEQUENCE.charAt(distance % SEQUENCE.length());
      }
    }
    return distance;
  }

  public String sortPath(String path) {
    return path;
  }
}
