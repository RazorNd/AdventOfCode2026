package ru.razornd.aoc.day07

import java.math.BigInteger

/** Solves both coordinates using the same sparse system of linear equations. */
internal class LocationEquations(private val locations: Map<String, List<Location>>) {
    fun solve(target: String): Point {
        val variableOrder = compareBy<String> { it != target }.thenBy { it }
        val pivots = sortedMapOf<String, Equation>(variableOrder)

        locations.forEach { (name, instructions) ->
            instructions.forEach { instruction ->
                val row = Equation()
                fun add(name: String, coefficient: Long) = row.add(name, Rational.of(coefficient))
                when (instruction) {
                    is Location.Absolute -> {
                        add(name, 1)
                        row.x = Rational.of(instruction.point.x)
                        row.y = Rational.of(instruction.point.y)
                    }

                    is Location.Relative -> {
                        add(name, 1)
                        add(instruction.base, -1)
                        row.x = Rational.of(instruction.offset.x)
                        row.y = Rational.of(instruction.offset.y)
                    }

                    is Location.Between -> {
                        add(name, 2)
                        add(instruction.first, -1)
                        add(instruction.second, -1)
                    }
                }
                while (row.coefficients.isNotEmpty()) {
                    val pivot = row.coefficients.keys.minWith(variableOrder)
                    val existing = pivots[pivot]
                    if (existing == null) {
                        row.divide(row.coefficients.getValue(pivot))
                        pivots[pivot] = row
                        break
                    }
                    row.subtract(existing, row.coefficients.getValue(pivot))
                }
                check(row.coefficients.isNotEmpty() || (row.x.isZero && row.y.isZero)) {
                    "Inconsistent location instructions"
                }
            }
        }

        val result = pivots[target] ?: error("Cannot resolve $target from location instructions")
        for ((pivot, row) in pivots) {
            if (pivot == target) continue
            val factor = result.coefficients[pivot] ?: continue
            result.subtract(row, factor)
        }
        check(result.coefficients.size == 1) { "Cannot resolve $target uniquely" }
        return Point(result.x.toLongExact(), result.y.toLongExact())
    }

    private class Equation {
        val coefficients = mutableMapOf<String, Rational>()
        var x = Rational.ZERO
        var y = Rational.ZERO

        fun add(name: String, value: Rational) {
            val sum = (coefficients[name] ?: Rational.ZERO) + value
            if (sum.isZero) coefficients.remove(name) else coefficients[name] = sum
        }

        fun divide(divisor: Rational) {
            coefficients.replaceAll { _, value -> value / divisor }
            x /= divisor
            y /= divisor
        }

        fun subtract(other: Equation, factor: Rational) {
            other.coefficients.forEach { (name, value) -> add(name, -(value * factor)) }
            x -= other.x * factor
            y -= other.y * factor
        }
    }
}

private class Rational private constructor(val numerator: BigInteger, val denominator: BigInteger) {
    val isZero: Boolean get() = numerator.signum() == 0

    operator fun plus(other: Rational): Rational =
        of(numerator * other.denominator + other.numerator * denominator, denominator * other.denominator)

    operator fun minus(other: Rational): Rational = this + -other
    operator fun unaryMinus(): Rational = Rational(-numerator, denominator)
    operator fun times(other: Rational): Rational = of(numerator * other.numerator, denominator * other.denominator)
    operator fun div(other: Rational): Rational = of(numerator * other.denominator, denominator * other.numerator)

    fun toLongExact(): Long {
        check(denominator == BigInteger.ONE) { "Coordinate is not an integer: $numerator/$denominator" }
        return numerator.longValueExact()
    }

    companion object {
        val ZERO = Rational(BigInteger.ZERO, BigInteger.ONE)

        fun of(value: Long): Rational = Rational(BigInteger.valueOf(value), BigInteger.ONE)

        private fun of(numerator: BigInteger, denominator: BigInteger): Rational {
            require(denominator.signum() != 0) { "Division by zero" }
            if (numerator.signum() == 0) return ZERO
            val gcd = numerator.gcd(denominator)
            val sign = if (denominator.signum() < 0) BigInteger.valueOf(-1) else BigInteger.ONE
            return Rational(numerator / gcd * sign, denominator / gcd * sign)
        }
    }
}
