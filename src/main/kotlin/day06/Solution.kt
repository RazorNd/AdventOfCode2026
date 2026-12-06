package ru.razornd.aoc.day06

import kotlin.io.path.Path
import kotlin.io.path.reader

fun main() {
    val lightingSystem = Path("input/day06-puzzle.txt").reader().buffered().useLines { LightingSystem.parse(it) }

    println("Part 1: ${part1(lightingSystem)}")
    val (x, y) = part2(lightingSystem)
    println("Part 2: $x,$y")
}

fun part1(lightingSystem: LightingSystem): Int = lightingSystem.corners
    .map { lightingSystem.distancesFrom(it) }
    .reduce { acc, pairs -> acc.intersect(pairs) }.single().first

fun part2(
    lightingSystem: LightingSystem,
    target: Int = 2026,
    knownCoordinates: Map<Int, Pair<Int, Int>> = mapOf(1 to (47 to 30), 2 to (29 to 59), 3 to (56 to 35)),
): Pair<Int, Int> {
    val corner = lightingSystem.corners.first()
    val distancesA = lightingSystem.distancesFrom(corner).toMap()
    val adjacentCorner = lightingSystem.corners.filter { it != corner }.minBy { distancesA.getValue(it) }
    val distancesB = lightingSystem.distancesFrom(adjacentCorner).toMap()
    val sideLength = distancesA.getValue(adjacentCorner)

    fun coordinates(id: Int): Pair<Int, Int> {
        val distanceA = distancesA.getValue(id)
        val distanceB = distancesB.getValue(id)
        val x = (distanceA - distanceB + sideLength) / 2
        return x to (distanceA - x)
    }

    val reference = knownCoordinates.entries.first()
    val orientations = listOf(false, true).flatMap { swap ->
        listOf(-1, 1).flatMap { signX ->
            listOf(-1, 1).map { signY ->
                { point: Pair<Int, Int> ->
                    val (x, y) = point
                    if (swap) signX * y to signY * x else signX * x to signY * y
                }
            }
        }
    }

    val results = orientations.mapNotNull { orient ->
        val (referenceX, referenceY) = orient(coordinates(reference.key))
        val offsetX = reference.value.first - referenceX
        val offsetY = reference.value.second - referenceY

        fun positioned(id: Int): Pair<Int, Int> {
            val (x, y) = orient(coordinates(id))
            return (x + offsetX) to (y + offsetY)
        }

        if (knownCoordinates.all { (id, point) -> positioned(id) == point }) positioned(target) else null
    }

    return results.single()
}
