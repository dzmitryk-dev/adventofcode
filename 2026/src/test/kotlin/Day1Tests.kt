import day1.parseInput
import day1.part1
import day1.part2
import org.assertj.core.api.Assertions.assertThat
import kotlin.test.Test

class Day1Tests {

    @Test
    fun testPart1() {
        val expected = 186276L
        val actual = part1(parseInput(example.lines()))

        assertThat(actual).isEqualTo(expected)
    }

    @Test
    fun testPart2() {
        val expected = 193050L
        val actual = part2(parseInput(example.lines()))

        assertThat(actual).isEqualTo(expected)
    }

    companion object {

        val example = """
            57
            57
            55
            57
            76
            78
            57
            45
            43
            78
            43
            76
            43
            78
            57
            45
            57
            76
            43
            43
            76
        """.trimIndent()
    }
}