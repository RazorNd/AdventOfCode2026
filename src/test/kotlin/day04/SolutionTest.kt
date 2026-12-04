package ru.razornd.aoc.day04

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class SolutionTest {
    @Test
    fun `merge combines known colors and preserves unknowns`() {
        assertThat(merge("r??", "?b?")).isEqualTo("rb?")
        assertThat(merge("rb", "rb")).isEqualTo("rb")
    }

    @Test
    fun `merge rejects conflicting colors`() {
        assertThat(merge("r?", "g?")).isNull()
    }

    @Test
    fun `merge preserves unmatched positions of shorter chunks`() {
        assertThat(merge("r?b", "rg")).isEqualTo("rgb")
        assertThat(merge("r", "rgb")).isEqualTo("rgb")
    }
}
