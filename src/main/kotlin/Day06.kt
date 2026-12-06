import kotlin.math.sqrt

fun main() {
    val manual = readInput("Day06")
    val connections = manual.flatMap {
        val (from, neighbours) = it.split("-")
        val connected = neighbours.split(",").map { neighbour -> neighbour.toInt() }
        connected.map { c -> c to from.toInt() } + connected.map { c -> from.toInt() to c }
    }.groupBy({ it.first }, { it.second })
//    println("points: ${connections.size}")
//    println(Day06.part1(connections))
//    println(Day06.part2(connections, 7, mapOf(1 to (11 to 20), 2 to (10 to 22), 3 to (12 to 20))))
    println(Day06.part2(connections, 2026, mapOf(1 to (47 to 30), 2 to (29 to 59), 3 to (56 to 35))))
}

object Day06 {

    private fun Map<Int, List<Int>>.diagonalId(pointid: Int, rightPointId: Int, belowPointId: Int) =
        this.getValue(rightPointId).intersect(this.getValue(belowPointId)).minus(pointid).first()

    private fun createGrid(
        manual: Map<Int, List<Int>>,
        startPosition: Map.Entry<Int, List<Int>>,
        transposition: Boolean = true
    ): List<List<Int>> {
        val size = sqrt(manual.size * 1.0).toInt()
        val grid = MutableList(size) { MutableList(size) { -1 } }

        for (i in 0..<size - 1) {
            for (j in 0..<size - 1) {
                if (i == 0 && j == 0) {
                    grid[0][0] = startPosition.key
                    if (transposition) {
                        grid[0][1] = startPosition.value[0]
                        grid[1][0] = startPosition.value[1]
                    } else {
                        grid[0][1] = startPosition.value[1]
                        grid[1][0] = startPosition.value[0]
                    }
                    grid[i + 1][j + 1] = manual.diagonalId(grid[i][j], grid[i][j + 1], grid[i + 1][j])
                } else if (i == 0) {
                    val next = (manual.getValue(grid[i][j]) - grid[i][j - 1] - grid[i + 1][j]).first()
                    grid[i][j + 1] = next
                    grid[i + 1][j + 1] = manual.diagonalId(grid[i][j], next, grid[i + 1][j])
                } else if (j == 0) {
                    val under = (manual.getValue(grid[i][j]) - grid[i][j + 1] - grid[i - 1][j]).first()
                    grid[i + 1][j] = under
                    grid[i + 1][j + 1] = manual.diagonalId(grid[i][j], under, grid[i][j + 1])
                } else {
                    grid[i + 1][j + 1] = manual.diagonalId(grid[i][j], grid[i + 1][j], grid[i][j + 1])
                }
            }
        }
        return grid
    }

    private fun List<List<Int>>.findCoords(id: Int): Pair<Int, Int>? {
        for (i in this.indices) {
            for (j in this[i].indices) {
                if (this[i][j] == id) {
                    return i to j
                }
            }
        }
        return null
    }

    private fun diff(oldCoords: Pair<Int, Int>, newCoords: Pair<Int, Int>): Pair<Int, Int> =
        newCoords.first - oldCoords.first to newCoords.second - oldCoords.second


    fun part1(manual: Map<Int, List<Int>>): Int {
        val grid = createGrid(manual, manual.minBy { it.value.size })
        val position = grid.size / 2
        return grid[position][position]
    }

    fun part2(manual: Map<Int, List<Int>>, lookupId: Int, known: Map<Int, Pair<Int, Int>>): Pair<Int, Int>? {
        val startPoints = manual.filter { it.value.size == 2 }

        startPoints.forEach { startPoint ->
            listOf(true, false).map { transposition ->
                val grid = createGrid(manual, startPoint, transposition)
                val move = known.map { (id, newCoords) ->
                    diff(requireNotNull(grid.findCoords(id)), newCoords)
                }
                if (move.all { it == move.first() }) {
                    val (di, dj) = move.first()
                    val (a, b) = requireNotNull(grid.findCoords(lookupId))
                    return a + di to b + dj
                }
            }
        }
        return null
    }
}

