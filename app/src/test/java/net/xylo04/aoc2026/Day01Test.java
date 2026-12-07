package net.xylo04.aoc2026;

import org.junit.Test;

import java.util.List;
import java.util.Set;

import static org.junit.Assert.assertEquals;

public class Day01Test {

  @Test
  public void testShortExample() {
    List<Integer> boxIds = List.of(57,
      57,
      55,
      57,
      76,
      78,
      57,
      45,
      43,
      78,
      43,
      76,
      43,
      78,
      57,
      45,
      57,
      76,
      43,
      43,
      76);
    Set<Integer> expectedMostCommon = Set.of(43, 57, 76);
    Set<Integer> actualMostCommon = new Day01().mostCommonIds(boxIds);
    assertEquals(3, actualMostCommon.size());
    assertEquals(expectedMostCommon, actualMostCommon);
  }
}
