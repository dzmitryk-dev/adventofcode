package day1

import com.adventofcode.utils.readInput
import com.adventofcode.utils.runPuzzle

fun main() {
    val input = readInput("day1.input")
    val parsedInput = parseInput(input)

    runPuzzle(1) {
        part1(parsedInput)
    }

    runPuzzle(2) {
        part2(parsedInput)
    }
}

fun parseInput(input: List<String>): IntArray =
    input.map(String::toInt).toIntArray()

fun part1(input: IntArray): Long {
    val map = mutableMapOf<Int, Int>()
    for (i in input) {
        map[i] = map.getOrDefault(i, 0 ) + 1
    }

    return map.entries.sortedByDescending { it.value }
        .take(3)
        .map { it.key.toLong() }
        .reduce { v1, v2 -> v1 * v2}
}

fun part2(input: IntArray): Long {
    val map = mutableMapOf<Int, Int>()
    for (i in input) {
        map[i] = map.getOrDefault(i, 0 ) + 1
    }

    return map.entries.sortedBy { it.value }
        .take(3)
        .map { it.key.toLong() }
        .reduce { v1, v2 -> v1 * v2}
}