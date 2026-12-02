import day2.part1
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.MethodSource

class Day2Tests {

    @ParameterizedTest
    @MethodSource("testData")
    fun part1Test(testCase: Pair<CharSequence, Int>) {
        assertThat(part1(testCase.first)).isEqualTo(testCase.second)
    }

    companion object {

        @JvmStatic
        fun testData() = listOf(
            "obbvb" to 16,
            "roygbv" to 11,
            "vbgyor" to 30,
            "vvvvvv" to 35,
        )
    }
}