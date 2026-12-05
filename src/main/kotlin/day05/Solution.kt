package ru.razornd.aoc.day05

import kotlin.io.path.Path
import kotlin.io.path.reader

fun main() {
    val input = Path("input/day05-puzzle.txt").reader().readLines().first()

    val buttons = Button.parse(input)
    println("Part 1: ${part1(buttons)}")
    println("Part 2: ${part2(buttons)}")
}

fun part1(buttons: List<Button>): Int = sequencesWithRepetition(buttons)
    .mapTo(HashSet()) { sequence ->
        sequence.fold(0) { value, button -> button.applyTo(value) }
    }
    .sum()

fun part2(buttons: List<Button>): Int {
    val result = mutableSetOf(0)
    val queue = ArrayDeque(listOf(0))
    while (queue.isNotEmpty()) {
        val value = queue.removeFirst()
        buttons.asSequence()
            .map { it.applyTo(value) }
            .filter { it <= 9999 && result.add(it) }
            .forEach { queue.addLast(it) }
    }
    return result.sum()
}

internal fun <T> sequencesWithRepetition(items: List<T>, maxLength: Int = 3): Sequence<List<T>> {
    require(maxLength >= 0) { "maxLength must be non-negative" }

    return sequence {
        var current: Sequence<List<T>> = sequenceOf(emptyList())
        repeat(maxLength + 1) {
            yieldAll(current)
            current = current.flatMap { prefix -> items.asSequence().map { prefix + it } }
        }
    }
}
