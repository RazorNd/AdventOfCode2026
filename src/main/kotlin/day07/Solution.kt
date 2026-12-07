package ru.razornd.aoc.day07

import kotlin.io.path.Path
import kotlin.io.path.reader

fun main() {
    val locationsMap = Path("input/day07-puzzle.txt").reader().buffered().useLines { Location.parse(it) }

    println("Part 1: ${part1(locationsMap)}")
    println("Part 2: ${part2(locationsMap)}")
}

fun part1(locations: Map<String, List<Location>>): Point = locations.resolvePoint("SHOVEL")

fun part2(locationsMap: Map<String, List<Location>>): Point = LocationEquations(locationsMap).solve("X")

fun Map<String, List<Location>>.resolvePoint(pointName: String): Point {
    val pointCache = mutableMapOf<String, Point>()

    fun findLocation(name: String): Point = pointCache.getOrPut(name) {
        when (val location = getValue(name).first()) {
            is Location.Absolute -> location.point
            is Location.Between -> findLocation(location.first).between(findLocation(location.second))
            is Location.Relative -> findLocation(location.base) + location.offset
        }
    }

    return findLocation(pointName)
}
