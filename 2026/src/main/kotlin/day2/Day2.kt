package day2

import com.adventofcode.utils.readInput
import com.adventofcode.utils.runPuzzle

fun main() {
    val input = readInput("day2.input").joinToString()

    runPuzzle(1) {
        part1(input)
    }

    runPuzzle(1) {
        part2(input)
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

fun part2(program: CharSequence): Int {
    // Step 1: Rearrange the program optimally
    val rearranged = rearrangeProgram(program)
    // Step 2: Reuse part1 to compute distance
    return part1(rearranged)
}

// Rearrange colors greedily to maximize total distance
private fun rearrangeProgram(program: CharSequence): String {
    // Count available colors
    val counts = mutableMapOf<Char, Int>()
    for (c in program) {
        counts[c] = (counts[c] ?: 0) + 1
    }

    var pos = 0
    val result = StringBuilder()
    val programLen = program.length

    while (result.length < programLen) {
        // Find the color with maximum distance from current position
        var bestColor: Char = ' '
        var bestDist = -1
        var bestIndex = PATTERN_LEN + 1

        for (color in PATTERN) {
            val count = counts[color] ?: 0
            if (count == 0) continue

            val colorIndex = PATTERN.indexOf(color)
            val dist = (colorIndex - pos % PATTERN_LEN + PATTERN_LEN) % PATTERN_LEN
            val actualDist = if (dist == 0) PATTERN_LEN else dist

            if (actualDist > bestDist || (actualDist == bestDist && colorIndex < bestIndex)) {
                bestDist = actualDist
                bestIndex = colorIndex
                bestColor = color
            }
        }

        // Use the best color
        counts[bestColor] = (counts[bestColor] ?: 0) - 1
        result.append(bestColor)
        pos += bestDist
    }

    return result.toString()
}

private const val PATTERN = "roygbv"
private const val PATTERN_LEN = PATTERN.length