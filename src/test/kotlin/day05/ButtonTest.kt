package ru.razornd.aoc.day05

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class ButtonTest {
    @Test
    fun `parse recognizes all button types in order`() {
        val buttons = Button.parse("[9] [*11] [/7] [1->8] [oct] [bksp] [9]")

        assertThat(buttons).containsExactly(
            Button.AppendDigit(9),
            Button.Multiply(11),
            Button.Divide(7),
            Button.Replace(1, 8),
            Button.Octal,
            Button.Backspace,
            Button.AppendDigit(9),
        )
    }

    @Test
    fun `append digit adds a digit to the right`() {
        val button = Button.AppendDigit(3)

        assertThat(button.applyTo(0)).isEqualTo(3)
        assertThat(button.applyTo(3)).isEqualTo(33)
        assertThat(Button.AppendDigit(0).applyTo(12)).isEqualTo(120)
    }

    @Test
    fun `multiply multiplies the displayed value`() {
        val button = Button.Multiply(11)

        assertThat(button.applyTo(0)).isEqualTo(0)
        assertThat(button.applyTo(123)).isEqualTo(1353)
    }

    @Test
    fun `divide rounds down`() {
        val button = Button.Divide(7)

        assertThat(button.applyTo(118)).isEqualTo(16)
        assertThat(button.applyTo(16)).isEqualTo(2)
        assertThat(button.applyTo(2)).isEqualTo(0)
    }

    @Test
    fun `replace changes every occurrence`() {
        val button = Button.Replace(1, 8)

        assertThat(button.applyTo(101)).isEqualTo(808)
        assertThat(button.applyTo(234)).isEqualTo(234)
        assertThat(Button.Replace(0, 8).applyTo(0)).isEqualTo(8)
        assertThat(Button.Replace(1, 0).applyTo(101)).isEqualTo(0)
    }

    @Test
    fun `octal replaces the value with its octal digits`() {
        assertThat(Button.Octal.applyTo(0)).isEqualTo(0)
        assertThat(Button.Octal.applyTo(123)).isEqualTo(173)
        assertThat(Button.Octal.applyTo(173)).isEqualTo(255)
    }

    @Test
    fun `backspace removes the rightmost digit`() {
        assertThat(Button.Backspace.applyTo(26)).isEqualTo(2)
        assertThat(Button.Backspace.applyTo(2)).isEqualTo(0)
        assertThat(Button.Backspace.applyTo(0)).isEqualTo(0)
        assertThat(Button.Backspace.applyTo(120)).isEqualTo(12)
    }
}
