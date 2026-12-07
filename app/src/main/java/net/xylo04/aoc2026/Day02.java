package net.xylo04.aoc2026;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.stream.Collectors;
import org.jspecify.annotations.NonNull;

public class Day02 {

  public static void main(String[] args) throws IOException {
    try (InputStream input = Day02.class.getResourceAsStream("/day02-input.txt")) {
      if (input == null) {
        throw new IllegalStateException("Missing resource: day02-input.txt");
      }

      List<String> lines =
          new String(input.readAllBytes(), StandardCharsets.UTF_8)
              .lines()
              .toList();
    }
  }

  public Integer distance(String path) {
    return null;
  }
}
