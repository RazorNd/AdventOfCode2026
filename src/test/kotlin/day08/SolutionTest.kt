package ru.razornd.aoc.day08

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class SolutionTest {
    @Test
    fun `part 1 example`() {
        val input = listOf("Seed: abcde", "Password start: 60", "Password length: 8")

        assertThat(part1(parseInput(input))).isEqualTo("dceacbed")
    }

    @Test
    fun `generator includes seed and reverses each copied segment`() {
        assertThat(generateStrings("abcde").take(4).toList())
            .containsExactly("abcde", "abcdea", "abcdeacb", "abcdeacbedc")
    }

    @Test
    fun `password can be entirely inside seed`() {
        val input = listOf("Seed: abcde", "Password start: 2", "Password length: 3")

        assertThat(part1(parseInput(input))).isEqualTo("bcd")
    }

    @Test
    fun `part 2 example`() {
        val input = listOf("Seed: abcde", "Password start: 60", "Password length: 8")

        assertThat(part2(parseInput(input))).isEqualTo("edebcaac")
    }

    @Test
    fun `backwards lookup agrees with generated string`() {
        val seed = "abcde"
        val generated = generateStrings(seed).take(101).last()

        generated.forEachIndexed { index, expected ->
            assertThat(charAt(seed, index.toLong() + 1))
                .describedAs("position %s", index + 1)
                .isEqualTo(expected)
        }
    }
}
