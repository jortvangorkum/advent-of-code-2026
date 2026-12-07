package puzzles.puzzle1

import java.io.File

fun puzzle1() {
  val lines = File("src/puzzles/puzzle1/input.txt").readLines()
  val numbers = lines.map { it.toInt() }
  val grouped = numbers.groupBy { it }

  part1(grouped)
  part2(grouped)
}

private fun part1(grouped: Map<Int, List<Int>>) {
  val sorted = grouped.entries.sortedByDescending { it.value.size }
  val threeMostCommon = sorted.take(3).map { it.key }

  println("Three most common: $threeMostCommon")

  val answer = threeMostCommon.reduce { acc, i -> acc * i }
  println("Part 1 -Answer: $answer")
}

private fun part2(grouped: Map<Int, List<Int>>) {
  val sorted = grouped.entries.sortedBy { it.value.size }
  val threeLeastCommon = sorted.take(3).map { it.key }

  println("Three least common: $threeLeastCommon")

  val answer = threeLeastCommon.reduce { acc, i -> acc * i }
  println("Part 2 - Answer: $answer")
}

