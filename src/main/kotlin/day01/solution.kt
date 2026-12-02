package ru.razornd.aoc.day01

import java.nio.file.Path
import kotlin.io.path.Path
import kotlin.io.path.reader

fun main() {
    val path = Path("input/day01-puzzle.txt")

    println("Part 1: ${part1(path)}")
    println("Part 2: ${part2(path)}")
}

private fun part1(path: Path): Int = countOccurrences(path)
    .sortedByDescending { it.value }
    .map { it.key }
    .take(3)
    .reduce { a, b -> a * b }

private fun part2(path: Path): Int = countOccurrences(path)
    .sortedBy { it.value }
    .map { it.key }
    .take(3).reduce { a, b -> a * b }

private fun countOccurrences(path: Path): Set<Map.Entry<Int, Int>> = path.reader()
    .buffered()
    .lineSequence()
    .map { it.toInt() }
    .groupingBy { it }
    .eachCount()
    .entries
