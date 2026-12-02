package day2

import com.adventofcode.utils.readInput
import com.adventofcode.utils.runPuzzle

fun main() {
    val input = readInput("day2.input").joinToString()

    runPuzzle(1) {
        part1(input)
    }
}

fun part1(program: CharSequence): Int {
    var pos = 0
    for (color in program) {
        val colorIndex = PATTERN.indexOf(color)
        // Circular distance from current position to color's position
        val dist = (colorIndex - pos % PATTERN_LEN + PATTERN_LEN) % PATTERN_LEN
        // If already at the color, full circle distance
        val actualDist = if (dist == 0) PATTERN_LEN else dist
        pos += actualDist
    }
    return pos
}

private const val PATTERN = "roygbv"
private const val PATTERN_LEN = PATTERN.length