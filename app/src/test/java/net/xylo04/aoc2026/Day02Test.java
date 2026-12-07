package net.xylo04.aoc2026;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class Day02Test {

  @Test
  public void testExample1() {
    String path = "roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv";
    Integer expectedDistance = 16;
    Integer actualDistance = new Day02().distance(path);
    assertEquals(expectedDistance, actualDistance);
  }

  @Test
  public void testExample2() {
    String path = "roygbv";
    Integer expectedDistance = 11;
    Integer actualDistance = new Day02().distance(path);
    assertEquals(expectedDistance, actualDistance);
  }

  @Test
  public void testExample3() {
    String path = "vbgyor";
    Integer expectedDistance = 30;
    Integer actualDistance = new Day02().distance(path);
    assertEquals(expectedDistance, actualDistance);
  }

  @Test
  public void testExample4() {
    String path = "vvvvvv";
    Integer expectedDistance = 35;
    Integer actualDistance = new Day02().distance(path);
    assertEquals(expectedDistance, actualDistance);
  }
}
