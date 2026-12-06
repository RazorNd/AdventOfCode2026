package ru.razornd.aoc.day06

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class LightingSystemTest {
    @Test
    fun `parse builds undirected connections without duplicates`() {
        val system = LightingSystem.parse(sequenceOf("1-2,3", "2-1", "4-2"))

        assertThat(system.nodes).containsExactlyInAnyOrderEntriesOf(
            mapOf(
                1 to setOf(2, 3),
                2 to setOf(1, 4),
                3 to setOf(1),
                4 to setOf(2),
            )
        )
    }

    @Test
    fun `corners are the lights with exactly two neighbors`() {
        val system = exampleSystem()

        assertThat(system.corners).containsExactlyInAnyOrder(4, 2, 3, 7)
    }

    @Test
    fun `distances from a corner are shortest distances to all lights`() {
        val system = exampleSystem()

        assertThat(system.distancesFrom(4)).containsExactlyInAnyOrder(
            4 to 0,
            9 to 1, 1 to 1,
            2 to 2, 6 to 2, 3 to 2,
            5 to 3, 8 to 3,
            7 to 4,
        )
    }

    @Test
    fun `distances from the center include all corners at distance two`() {
        val system = exampleSystem()

        assertThat(system.distancesFrom(6)).containsExactlyInAnyOrder(
            6 to 0,
            9 to 1, 1 to 1, 5 to 1, 8 to 1,
            4 to 2, 2 to 2, 3 to 2, 7 to 2,
        )
    }

    @Test
    fun `distances exclude unreachable lights`() {
        val system = LightingSystem.parse(sequenceOf("1-2", "3-4"))

        assertThat(system.distancesFrom(1)).containsExactlyInAnyOrder(1 to 0, 2 to 1)
    }

    private fun exampleSystem(): LightingSystem = LightingSystem.parse(
        sequenceOf("7-8", "6-9,8", "1-4,6", "5-7,6,2", "9-2,4", "3-1", "8-3")
    )
}
