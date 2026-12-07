package net.xylo04.aoc2026;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class Day01 {

  public static void main(String[] args) {

  }

  public Set<Integer> mostCommonIds(List<Integer> boxIds) {
    Map<Integer, Integer> frequencyMap = new HashMap<>();
    for (Integer id : boxIds) {
      frequencyMap.put(id, frequencyMap.getOrDefault(id, 0) + 1);
    }
    return frequencyMap.entrySet().stream()
      .sorted((Map.Entry.<Integer, Integer>comparingByValue().reversed()))
      .limit(3)
      .map(Map.Entry::getKey)
      .collect(Collectors.toSet());
  }
}
