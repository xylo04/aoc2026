package net.xylo04.aoc2026;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class Day02Test {

  @Test
  public void testExample1() {
    String path = "obbvb";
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

  @Test
  public void testSortExample1() {
    String path = "rybryb";
    Integer expectedDistance = 32;

    Day02 day02 = new Day02();
    path = day02.sortPath(path);
    Integer actualDistance = day02.distance(path);
    assertEquals(expectedDistance, actualDistance);
  }

  @Test
  public void testSortExample2() {
    String path = "vrvbvg";
    Integer expectedDistance = 33;

    Day02 day02 = new Day02();
    path = day02.sortPath(path);
    Integer actualDistance = day02.distance(path);
    assertEquals(expectedDistance, actualDistance);
  }

  @Test
  public void testSortExample3() {
    String path = "groovyyoyo";
    Integer expectedDistance = 55;

    Day02 day02 = new Day02();
    path = day02.sortPath(path);
    Integer actualDistance = day02.distance(path);
    assertEquals(expectedDistance, actualDistance);
  }

  @Test
  public void testSortExample4() {
    String path = "roygbvroygbvroygbv";
    Integer expectedDistance = 103;

    Day02 day02 = new Day02();
    path = day02.sortPath(path);
    Integer actualDistance = day02.distance(path);
    assertEquals(expectedDistance, actualDistance);
  }
}
