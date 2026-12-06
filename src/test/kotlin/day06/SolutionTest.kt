package ru.razornd.aoc.day06

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import kotlin.io.path.Path
import kotlin.io.path.reader

class SolutionTest {
    @Test
    fun `part 1 example`() {
        val lines = Path("input/day06-test.txt").reader().readLines()

        assertThat(part1(LightingSystem.parse(lines.asSequence()))).isEqualTo(6)
    }

    @Test
    fun `part 2 example`() {
        val lines = Path("input/day06-test.txt").reader().readLines()
        val lightingSystem = LightingSystem.parse(lines.asSequence())

        val result = part2(
            lightingSystem,
            target = 7,
            knownCoordinates = mapOf(1 to (11 to 20), 2 to (10 to 22), 3 to (12 to 20)),
        )

        assertThat(result).isEqualTo(12 to 22)
    }

    @Test
    fun `part 2 handles every orientation and different input order`() {
        val lines = Path("input/day06-test.txt").reader().readLines()
        val originalCoordinates = mapOf(1 to (0 to 1), 2 to (2 to 0), 3 to (0 to 2), 7 to (2 to 2))

        for (input in listOf(lines, lines.reversed())) {
            val lightingSystem = LightingSystem.parse(input.asSequence())
            for (swap in listOf(false, true)) {
                for (signX in listOf(-1, 1)) {
                    for (signY in listOf(-1, 1)) {
                        val transformed = originalCoordinates.mapValues { (_, point) ->
                            val (x, y) = point
                            if (swap) (signX * y + 10) to (signY * x + 20)
                            else (signX * x + 10) to (signY * y + 20)
                        }
                        val anchors = transformed.filterKeys { it != 7 }

                        assertThat(part2(lightingSystem, target = 7, knownCoordinates = anchors))
                            .isEqualTo(transformed.getValue(7))
                    }
                }
            }
        }
    }
}
