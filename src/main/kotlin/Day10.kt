fun main() {
    val input = readInput("Day10")
    val regions = input.map { row ->
        row.toCharArray()
    }

    println(Day10.part1(regions))
}

object Day10 {
    fun part1(regions: List<CharArray>): Long {
        val splits = regions.indices.filter { regions[it].isEmpty() }
        val starts = listOf(0) + splits.map { it + 1 }
        val ends = splits + listOf(regions.size)

        val sublists = starts.zip(ends)
        println(sublists)

        val regs = sublists.map { (start, end) ->
            regions.subList(start, end)
        }


        return regs.map { region ->
            println("region:")
            region.forEach { row ->
                row.forEach { c ->
                    print(c)
                }
                println()
            }
            findValue(region)
        }.reduce { acc, i -> acc * i }
    }

    fun findValue(region: List<CharArray>): Long {
        fun nextMoves(vertex: Vertex): List<Vertex> =
            listOf(
                vertex.x - 1 to vertex.y,
                vertex.x + 1 to vertex.y,
                vertex.x to vertex.y + 1,
                vertex.x to vertex.y - 1
            )
                .minus(
                    (vertex.path.lastOrNull()
                        ?.let { listOf(it) } ?: emptyList()).toSet())
                .filter { (a, b) ->
                    val tileValue = region.getOrNull(a)?.getOrNull(b)
                    when (tileValue) {
                        '.' -> true
                        'S' -> true
                        else -> false
                    }
                }.map { (x, y) ->
                    val path = vertex.path + (vertex.x to vertex.y)
                    Vertex(x, y, path)
                }

        fun findPath(vertex: Vertex): Long {
            val visited = mutableSetOf<Vertex>()
            val queue = ArrayDeque<Vertex>()
            queue.add(vertex)
            var found: Vertex? = null
            while (queue.isNotEmpty() && found == null) {
                val vertex = queue.removeFirst()
                if (region.getOrNull(vertex.x)?.getOrNull(vertex.y) == 'S') {
                    found = vertex
                } else {
                    if (vertex !in visited) {
                        visited.add(vertex)
                        val children = nextMoves(vertex)
                        queue.addAll(children)
                    }
                }
            }
            return requireNotNull(found).path.size.toLong()
        }

        val startingPoints = region[1].indices.filter { region[1][it] == '@' }
        return startingPoints.sumOf {
            println("startingPoint: $it")
            findPath(Vertex(1, it, emptyList()))
        }
    }

    data class Vertex(val x: Int, val y: Int, val path: List<Pair<Int, Int>>)

}
