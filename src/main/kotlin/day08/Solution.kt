package ru.razornd.aoc.day08

import kotlin.io.path.Path
import kotlin.io.path.reader

fun main() {
    val input = Path("input/day08-puzzle.txt").reader().useLines { parseInput(it) }

    println("Part 1: ${part1(input)}")
    println("Part 2: ${part2(input)}")
}

fun part1(input: Input): String {
    val from = input.start - 1
    val until = from + input.length

    return generateStrings(input.seed)
        .first { it.length >= until }
        .substring(from, until)
}

fun part2(input: Input): String {
    val actualStart = input.start + 100_000_000_000_000L

    return buildString(input.length) {
        repeat(input.length) { offset ->
            append(charAt(input.seed, actualStart + offset))
        }
    }
}

data class Input(val seed: String, val start: Int, val length: Int)

private fun parseInput(lines: Sequence<String>): Input {
    val parameters = lines.filter { it.isNotBlank() }.associate { line ->
        val (name, value) = line.split(":", limit = 2)
        name.trim() to value.trim()
    }
    return Input(
        parameters.getValue("Seed"),
        parameters.getValue("Password start").toInt(),
        parameters.getValue("Password length").toInt(),
    )
}

internal fun charAt(seed: String, position: Long): Char {
    fun lengthAfter(step: Long): Long = seed.length.toLong() + step * (step + 1) / 2

    var i = position
    while (i > seed.length) {
        var left = 1L
        var right = 1L
        while (lengthAfter(right) < i) {
            right *= 2
        }
        while (left < right) {
            val middle = (left + right) / 2
            if (lengthAfter(middle) >= i) {
                right = middle
            } else {
                left = middle + 1
            }
        }

        val offset = i - lengthAfter(left - 1)
        i = 2 * left - offset
    }
    return seed[(i - 1).toInt()]
}

internal fun generateStrings(seed: String): Sequence<String> =
    generateSequence(seed to 1) { (current, step) ->
        val addition = current.substring(step - 1, 2 * step - 1).reversed()
        (current + addition) to (step + 1)
    }.map { (current, _) -> current }
