package ru.razornd.aoc.day07

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import kotlin.io.path.Path
import kotlin.io.path.reader

class LocationTest {
    @Test
    fun `parse example instructions`() {
        val locations = Path("input/day07-test.txt").reader().buffered().useLines { Location.parse(it) }

        assertThat(locations).containsExactlyInAnyOrderEntriesOf(
            mapOf(
                "A" to listOf(Location.Absolute(Point(10606, 13707))),
                "B" to listOf(Location.Relative("A", Point(17, -161))),
                "C" to listOf(Location.Relative("D", Point(-91, 60))),
                "E" to listOf(Location.Absolute(Point(10379, 13888))),
                "G" to listOf(Location.Relative("H", Point(0, 0))),
                "SHOVEL" to listOf(Location.Between("F", "C")),
                "F" to listOf(Location.Absolute(Point(9960, 13817))),
                "D" to listOf(Location.Between("E", "B"))
            ),
        )
    }

    @Test
    fun `parse multiple instructions for a location in input order`() {
        val locations = Location.parse(sequenceOf("A is at 1,2", "A is +3,-4 from B"))

        assertThat(locations.getValue("A"))
            .containsExactly(Location.Absolute(Point(1, 2)), Location.Relative("B", Point(3, -4)))
    }
}
