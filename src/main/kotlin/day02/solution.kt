package ru.razornd.aoc.day02

import java.nio.file.Path
import kotlin.io.path.Path
import kotlin.io.path.reader

@JvmInline
value class Command(val value: Int) {
    init {
        require(value in 0..5) { "Command value must be between 0 and 5" }
    }

    fun distanceTo(next: Command): Int = (next.value - value + 5) % 6 + 1
}

fun Char.toCommand(): Command = Command(
    when (this) {
        'r' -> 0
        'o' -> 1
        'y' -> 2
        'g' -> 3
        'b' -> 4
        'v' -> 5
        else -> throw IllegalArgumentException("Unknown command: $this")
    }
)

fun main() {
    val path = Path("input/day02-puzzle.txt")

    println("Part 1: ${part1(path)}")
    println("Part 2: ${part2(path)}")
}

private fun part1(path: Path): Int = path.reader().useLines { lines ->
    lines.flatMap { it.asSequence() }
        .map(Char::toCommand)
        .fold(0 to Command(0)) { (distance, current), next ->
            (distance + current.distanceTo(next)) to next
        }
        .first
}

private fun countCommands(path: Path): Map<Command, Int> = path.reader().useLines { lines ->
    lines.flatMap { it.asSequence() }
        .map(Char::toCommand)
        .groupingBy { it }
        .eachCount()
}

private fun part2(path: Path): Int {
    val remaining = countCommands(path).toMutableMap()

    var current = Command(0)
    var distance = 0

    fun bestNextCommand() = (0..5).map { offset -> Command((current.value - offset + 6) % 6) }.first { it in remaining }

    while (remaining.isNotEmpty()) {
        val next = bestNextCommand()
        val count = checkNotNull(remaining.remove(next))
        distance += current.distanceTo(next) + (count - 1) * 6
        current = next
    }

    return distance
}
