package ru.razornd.aoc.day07

sealed interface Location {
    data class Absolute(val point: Point) : Location
    data class Relative(val base: String, val offset: Point) : Location
    data class Between(val first: String, val second: String) : Location

    companion object {
        private val absolute = Regex("""([A-Z]+) is at ([+-]?\d+),([+-]?\d+)""")
        private val relative = Regex("""([A-Z]+) is ([+-]?\d+),([+-]?\d+) from ([A-Z]+)""")
        private val between = Regex("""([A-Z]+) is between ([A-Z]+) and ([A-Z]+)""")

        fun parse(lines: Sequence<String>): Map<String, List<Location>> =
            lines.map { parseLine(it) }.groupBy({ it.first }, { it.second })

        private fun parseLine(line: String): Pair<String, Location> {
            absolute.matchEntire(line)?.destructured?.let { (name, x, y) ->
                return name to Absolute(Point(x.toLong(), y.toLong()))
            }
            relative.matchEntire(line)?.destructured?.let { (name, x, y, base) ->
                return name to Relative(base, Point(x.toLong(), y.toLong()))
            }
            between.matchEntire(line)?.destructured?.let { (name, first, second) ->
                return name to Between(first, second)
            }
            error("Invalid location instruction: $line")
        }
    }
}
