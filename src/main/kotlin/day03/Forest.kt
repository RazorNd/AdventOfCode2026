package ru.razornd.aoc.day03

class Forest private constructor(
    private val trees: BooleanArray,
    val width: Int,
    val height: Int,
) {
    init {
        require(width >= 0 && height >= 0 && width * height == trees.size) {
            "Forest dimensions must match the number of cells"
        }
    }

    constructor(rows: List<BooleanArray>) : this(
        trees = rows.flatMap { it.asIterable() }.toBooleanArray(),
        width = rows.first().size,
        height = rows.size,
    ) {
        require(rows.all { it.size == width }) { "All rows must have the same size" }
    }

    val indexes: Sequence<Pair<Int, Int>> = indexesFrom(0, 0)

    fun treePositions(): Sequence<Pair<Int, Int>> = indexes.filter { (x, y) -> this[x, y] }

    fun xPositionsToRightOf(tx: Int): IntRange = ((tx + 1) until width)

    fun positionsBelowRightOf(tx: Int, ty: Int) = indexesFrom(tx + 1, ty)

    operator fun get(x: Int, y: Int): Boolean = trees[y * width + x]

    operator fun get(index: Pair<Int, Int>): Boolean = this[index.first, index.second]

    operator fun contains(index: Pair<Int, Int>): Boolean =
        index.first in 0 until width && index.second in 0 until height

    private fun indexesFrom(startX: Int, startY: Int) = sequence {
        for (y in startY until height) {
            for (x in startX until width) {
                yield(x to y)
            }
        }
    }
}
