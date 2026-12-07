package net.xylo04.aoc2026;

import org.jspecify.annotations.NonNull;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.stream.Collectors;

public class Day01 {

  public static void main(String[] args) throws IOException {
    try (InputStream input = Day01.class.getResourceAsStream("/day01-input.txt")) {
      if (input == null) {
        throw new IllegalStateException("Missing resource: day01-input.txt");
      }

      List<Integer> boxIds = new String(input.readAllBytes(), StandardCharsets.UTF_8)
        .lines()
        .map(Integer::parseInt)
        .toList();
      Set<Integer> mostCommon = new Day01().mostCommonIds(boxIds);
      System.out.println("Most common box IDs: " + mostCommon);
      System.out.println("Product of most common box IDs: "
        + mostCommon.stream().reduce(1, (a, b) -> a * b));

      Set<Integer> leastCommon = new Day01().leastCommonIds(boxIds);
      System.out.println("Least common box IDs: " + leastCommon);
      System.out.println("Product of least common box IDs: "
        + leastCommon.stream().reduce(1, (a, b) -> a * b));
    }
  }

  public Set<Integer> mostCommonIds(List<Integer> boxIds) {
    Comparator<Map.Entry<Integer, Integer>> comparator = Map.Entry.<Integer, Integer>comparingByValue().reversed();
    return topThreeIds(boxIds, comparator);
  }

  public Set<Integer> leastCommonIds(List<Integer> boxIds) {
    Comparator<Map.Entry<Integer, Integer>> comparator = Map.Entry.comparingByValue();
    return topThreeIds(boxIds, comparator);
  }

  private static @NonNull Set<Integer> topThreeIds(List<Integer> boxIds, Comparator<Map.Entry<Integer, Integer>> comparator) {
    Map<Integer, Integer> frequencyMap = new HashMap<>();
    for (Integer id : boxIds) {
      frequencyMap.put(id, frequencyMap.getOrDefault(id, 0) + 1);
    }
    return frequencyMap.entrySet().stream()
      .sorted(comparator)
      .limit(3)
      .map(Map.Entry::getKey)
      .collect(Collectors.toSet());
  }
}
