package puzzles.puzzle2

import java.io.File

fun puzzle2() {
  val instructions = File("src/puzzles/puzzle2/input.txt").readText()

  val totalDistance = part1(instructions)
  println(totalDistance)

  val maxDistanceInstructions = part2(instructions)
  val maxDistance = part1(maxDistanceInstructions)
  println(maxDistance)
}

val sequence = charArrayOf('r', 'o', 'y', 'g', 'b', 'v')

private fun part1(instructions: String): Int =
    instructions
        .fold('r' to 0) { (pos, totalDist), inst ->
          val posIndex = sequence.indexOf(pos)
          val instIndex = sequence.indexOf(inst)

          val loopDist = if (instIndex <= posIndex) sequence.size else 0
          val dist = instIndex - posIndex + loopDist

          inst to totalDist + dist
        }
        .component2()

val maxSequence = charArrayOf('r', 'v', 'b', 'g', 'y', 'o')

private fun part2(instructions: String): String {
  val countedInst = instructions.groupingBy { it }.eachCount()

  return maxSequence.fold("") { acc, i ->
    acc + "$i".repeat(countedInst[i] ?: 0)
  }
}
