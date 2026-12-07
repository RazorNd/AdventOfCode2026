package ru.razornd.aoc.day07

data class Point(val x: Long, val y: Long) {
    operator fun plus(other: Point): Point = Point(
        x + other.x,
        y + other.y,
    )

    operator fun minus(other: Point): Point = Point(x - other.x, y - other.y)

    operator fun times(factor: Long): Point = Point(x * factor, y * factor)

    operator fun div(divisor: Long): Point {
        require(divisor != 0L) { "Divisor must not be zero" }
        require(x % divisor == 0L && y % divisor == 0L) { "Point coordinates must be exactly divisible by $divisor" }
        require(divisor != -1L || (x != Long.MIN_VALUE && y != Long.MIN_VALUE)) { "Point division overflows" }
        return Point(x / divisor, y / divisor)
    }

    fun between(other: Point): Point = (this + other) / 2

    override fun toString() = "$x,$y"
}
