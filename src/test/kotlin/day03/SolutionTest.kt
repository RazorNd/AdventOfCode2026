package ru.razornd.aoc.day03

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.MethodSource

class SolutionTest {
    @ParameterizedTest
    @MethodSource("forests")
    fun `part 2 counts squares in example forests`(forest: Forest, expected: Int) {
        assertThat(part2(forest)).isEqualTo(expected)
    }

    companion object {
        @JvmStatic
        fun forests(): List<Arguments> = listOf(
            example(
                1,
                """
                #...#
                .....
                .....
                .....
                #...#
                """,
            ),
            example(
                1,
                """
                .#...
                ....#
                .....
                #....
                ...#.
                """,
            ),
            example(
                1,
                """
                ..#..
                .....
                #...#
                .....
                ..#..
                """,
            ),
            example(
                1,
                """
                ....#..
                .......
                #......
                .......
                ......#
                .......
                ..#....
                """,
            ),
            example(
                6,
                """
                #..#..#
                .......
                .......
                #..#..#
                .......
                .......
                #..#..#
                """,
            ),
            example(
                6,
                """
                ..#....
                ....#..
                .#....#
                ...#...
                #....#.
                ..#....
                ....#..
                """,
            ),
            example(
                5,
                """
                #.###
                .##.#
                ##.##
                .#.#.
                .##.#
                """,
            ),
            example(
                196,
                """
                #######
                #######
                #######
                #######
                #######
                #######
                #######
                """,
            ),
        )

        private fun example(expected: Int, map: String): Arguments {
            val rows = map.trimIndent().lines().map { row ->
                row.map { it == '#' }.toBooleanArray()
            }
            return Arguments.of(Forest(rows), expected)
        }
    }
}
