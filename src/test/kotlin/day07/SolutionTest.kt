package ru.razornd.aoc.day07

import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.Test
import kotlin.io.path.Path
import kotlin.io.path.reader

class SolutionTest {
    @Test
    fun `part 1 example`() {
        val locations = Path("input/day07-test.txt").reader().buffered().useLines { Location.parse(it) }

        assertThat(part1(locations)).isEqualTo(Point(10185, 13797))
    }

    @Test
    fun `part 1 uses the first instruction for each location`() {
        val locations = Location.parse(
            sequenceOf("SHOVEL is +1,+2 from A", "SHOVEL is at 99,99", "A is at 10,20", "A is at 30,40")
        )

        assertThat(part1(locations)).isEqualTo(Point(11, 22))
    }

    @Test
    fun `part 2 resolves instructions in both directions`() {
        val locations = Location.parse(
            sequenceOf(
                "X is between B and C",
                "B is +3,-4 from A",
                "A is at 10,20",
                "M is between B and C",
                "M is at 15,18",
            )
        )

        assertThat(part2(locations)).isEqualTo(Point(15, 18))
    }

    @Test
    fun `part 2 resolves a base from a relative location`() {
        val locations = Location.parse(sequenceOf("A is +3,-4 from X", "A is at 13,16"))

        assertThat(part2(locations)).isEqualTo(Point(10, 20))
    }

    @Test
    fun `part 2 shares coordinates between locations with identical instructions`() {
        val locations = Location.parse(
            sequenceOf(
                "X is between B and C",
                "A is between B and C",
                "A is at 13,16",
            )
        )

        assertThat(part2(locations)).isEqualTo(Point(13, 16))
    }

    @Test
    fun `part 2 reports when no more points can be resolved`() {
        val locations = Location.parse(sequenceOf("X is +1,+2 from A"))

        assertThatThrownBy { part2(locations) }
            .isInstanceOf(IllegalStateException::class.java)
            .hasMessageContaining("Cannot resolve X")
    }

    @Test
    fun `part 2 solves simultaneous equations and ignores free variables`() {
        val locations = Location.parse(
            sequenceOf(
                "M is between X and A",
                "M is at 5,7",
                "A is +2,+4 from X",
                "FREE is +1,+2 from UNKNOWN",
            )
        )

        assertThat(part2(locations)).isEqualTo(Point(4, 5))
    }

    @Test
    fun `part 2 rejects inconsistent instructions`() {
        val locations = Location.parse(sequenceOf("X is at 1,2", "X is at 3,4"))

        assertThatThrownBy { part2(locations) }
            .isInstanceOf(IllegalStateException::class.java)
            .hasMessageContaining("Inconsistent")
    }

    @Test
    fun `part 2 handles fractional intermediate coordinates`() {
        val locations = Location.parse(
            sequenceOf(
                "A is at 0,0", "B is at 1,1", "C is at 2,2",
                "M is between A and B", "N is between B and C", "X is between M and N",
            )
        )

        assertThat(part2(locations)).isEqualTo(Point(1, 1))
    }
}
