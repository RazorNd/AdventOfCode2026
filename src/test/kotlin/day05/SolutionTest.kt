package ru.razornd.aoc.day05

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class SolutionTest {
    @Test
    fun `sequences include every order and allow repetitions`() {
        val sequences = sequencesWithRepetition(listOf("a", "b"), maxLength = 2).toList()

        assertThat(sequences).containsExactly(
            emptyList(),
            listOf("a"),
            listOf("b"),
            listOf("a", "a"),
            listOf("a", "b"),
            listOf("b", "a"),
            listOf("b", "b"),
        )
    }

    @Test
    fun `sequences include three presses by default`() {
        assertThat(sequencesWithRepetition(listOf(1)).toList()).containsExactly(
            emptyList(),
            listOf(1),
            listOf(1, 1),
            listOf(1, 1, 1),
        )
    }

    @Test
    fun `empty input or zero maximum length gives only the empty sequence`() {
        assertThat(sequencesWithRepetition(emptyList<Int>()).toList()).containsExactly(emptyList())
        assertThat(sequencesWithRepetition(listOf(1), maxLength = 0).toList()).containsExactly(emptyList())
    }

    @Test
    fun `part 1 example`() {
        val buttons = Button.parse("[9] [*9] [/2] [1->9] [oct] [bksp]")

        assertThat(part1(buttons)).isEqualTo(4268L)
    }

    @Test
    fun `part 2 example`() {
        val buttons = Button.parse("[9] [*9] [/2] [1->9] [oct] [bksp]")

        assertThat(part2(buttons)).isEqualTo(35332647)
    }

}
