package ru.razornd.aoc.day03

import kotlin.io.path.Path
import kotlin.io.path.reader

fun main() {
    val forest = Path("input/day03-puzzle.txt").reader().useLines { lines ->
        Forest(lines.map { line -> line.map { it == '#' }.toBooleanArray() }.toList())
    }

    println("Part 1: ${part1(forest)}")
    println("Part 2: ${part2(forest)}")
}

fun part1(forest: Forest): Int = forest.treePositions()
    .sumOf { (tx, ty) ->
        forest.xPositionsToRightOf(tx)
            .filter { forest[it, ty] }
            .map { it - tx }
            .filter { d -> (ty + d) < forest.height }
            .count { d -> forest[tx, ty + d] && forest[tx + d, ty + d] }
    }

fun part2(forest: Forest): Int = forest.treePositions()
    .sumOf { (tx, ty) ->
        forest.positionsBelowRightOf(tx, ty)
            .filter { (x, y) -> forest[x, y] }
            .map { (x, y) -> x - tx to y - ty }
            .map { (dx, dy) -> listOf(tx - dy to ty + dx, (tx + dx - dy) to (ty + dy + dx)) }
            .filter { corners -> corners.all { it in forest } }
            .count { corners -> corners.all { forest[it] } }
    }


