package ru.razornd.aoc.day07

import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.Test

class PointTest {
    @Test
    fun `add and divide points`() {
        assertThat(Point(10, -4) + Point(-2, 8)).isEqualTo(Point(8, 4))
        assertThat(Point(8, -4) / 2).isEqualTo(Point(4, -2))
    }

    @Test
    fun `find midpoint`() {
        assertThat(Point(9960, 13817).between(Point(10410, 13777))).isEqualTo(Point(10185, 13797))
    }

    @Test
    fun `reject inexact division`() {
        assertThatThrownBy { Point(1, 2) / 2 }.isInstanceOf(IllegalArgumentException::class.java)
        assertThatThrownBy { Point(1, 2) / 0 }.isInstanceOf(IllegalArgumentException::class.java)
    }
}
