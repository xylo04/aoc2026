package net.xylo04.aoc2026;

import org.junit.Test;

import java.util.List;
import java.util.Set;

import static org.junit.Assert.assertEquals;

public class Day01Test {

  private static final List<Integer> BOX_IDS = List.of(57,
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

  @Test
  public void testMostCommonIds() {
    Set<Integer> expectedMostCommon = Set.of(43, 57, 76);
    Set<Integer> actualMostCommon = new Day01().mostCommonIds(BOX_IDS);
    assertEquals(3, actualMostCommon.size());
    assertEquals(expectedMostCommon, actualMostCommon);
  }

  @Test
  public void testLeastCommonIds() {
    Set<Integer> expectedMostCommon = Set.of(45, 78, 55);
    Set<Integer> actualMostCommon = new Day01().leastCommonIds(BOX_IDS);
    assertEquals(3, actualMostCommon.size());
    assertEquals(expectedMostCommon, actualMostCommon);
  }
}
