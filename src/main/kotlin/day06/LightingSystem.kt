package ru.razornd.aoc.day06

class LightingSystem private constructor(
    val nodes: Map<Int, Set<Int>>,
) {

    val corners: Set<Int> = nodes.filter { it.value.size == 2 }.keys.toSet()

    fun distancesFrom(node: Int): Set<Pair<Int, Int>> = buildSet {
        val queue = ArrayDeque(listOf(node to 0))
        val visited = mutableSetOf<Int>()
        while (queue.isNotEmpty()) {
            val (node, distance) = queue.removeFirst()
            if (visited.add(node)) {
                add(node to distance)
                queue.addAll(nodes[node]!!.filter { it !in visited }.map { it to distance + 1 })
            }
        }
    }

    companion object {
        fun parse(lines: Sequence<String>): LightingSystem {
            val nodes = mutableMapOf<Int, MutableSet<Int>>()

            lines.forEach { line ->
                val (from, to) = line.split("-")
                val fromId = from.toInt()

                to.split(",").forEach {
                    val toId = it.toInt()
                    nodes.getOrPut(fromId) { mutableSetOf() }.add(toId)
                    nodes.getOrPut(toId) { mutableSetOf() }.add(fromId)
                }
            }

            return LightingSystem(nodes.mapValues { it.value.toSet() })
        }
    }
}
