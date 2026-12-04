package ru.razornd.aoc.day04

import kotlin.io.path.Path
import kotlin.io.path.reader

fun main() {
    val lines = Path("input/day04-puzzle.txt").reader().readLines()

    println("Part 1: ${part1(lines)}")
    println("Part 2: ${part2(lines)}")
}

fun part1(lines: List<String>): Int = lines.sumOf { shortestPatternLength(it) }

fun part2(lines: List<String>): Int = shortestPatternLength(lines.joinToString(separator = ""))

private fun shortestPatternLength(line: String): Int = (1..line.length).first { n ->
    line.chunked(n).canMerge()
}

private fun List<String>.canMerge(): Boolean {
    reduce { pattern, chunk -> merge(pattern, chunk) ?: return false }
    return true
}

internal fun merge(a: String, b: String): String? = buildString(maxOf(a.length, b.length)) {
    a.zip(b) { left, right -> merge(left, right) ?: return null }.forEach { append(it) }

    val longer = listOf(a, b).maxBy { it.length }

    append(longer, this.length, longer.length)
}

internal fun merge(a: Char, b: Char): Char? = when {
    a == '?' -> b
    b == '?' || a == b -> a
    else -> null
}
