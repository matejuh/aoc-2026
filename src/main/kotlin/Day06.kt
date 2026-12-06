import kotlin.math.ceil
import kotlin.math.sqrt

fun main() {
    val manual = readInput("Day06")
    val connections = manual.flatMap {
        val (from, neighbours) = it.split("-")
        val connected = neighbours.split(",").map { neighbour -> neighbour.toInt() }
        connected.map { c -> c to from.toInt() } + connected.map { c -> from.toInt() to c }
    }.groupBy({ it.first }, { it.second })
//    println("points: ${connections.size}")
    println(Day06.part1(connections))
}

object Day06 {
    fun part1(manual: Map<Int, List<Int>>): Int {
        val size = sqrt(manual.size * 1.0).toInt()
        val position = size / 2
        val grid = MutableList(size) { MutableList(size) { -1 } }

        for (i in 0..<size - 1) {
            for (j in 0..<size - 1) {
                println("position: [$i, $j]")
                if (i == 0 && j == 0) {
                    val startPoint = manual.minBy { it.value.size }
                    println("startPoint: $startPoint")
                    grid[0][0] = startPoint.key
                    grid[0][1] = startPoint.value[0]
                    grid[1][0] = startPoint.value[1]
                    val uhlopricka =
                        manual[grid[i][j + 1]]?.intersect(manual[grid[i + 1][j]].orEmpty())?.minus(grid[i][j])
                            ?.firstOrNull()
                    println("uhlopricka: $uhlopricka")
                    grid[i + 1][j + 1] = uhlopricka!!
                } else if (i == 0) {
                    println(manual.getValue(grid[i][j]))
                    val vedle = (manual.getValue(grid[i][j]) - grid[i][j - 1] - grid[i + 1][j]).firstOrNull()!!
                    println("vedle: $vedle")
                    grid[i][j + 1] = vedle
                    val uhlopricka =
                        manual[vedle]?.intersect(manual[grid[i + 1][j]].orEmpty())?.minus(grid[i][j])?.firstOrNull()
                    println("uhlopricka: $uhlopricka")
                    grid[i + 1][j + 1] = uhlopricka!!
                } else if (j == 0) {
                    println(manual.getValue(grid[i][j]))
                    val pod = (manual.getValue(grid[i][j]) - grid[i][j + 1] - grid[i - 1][j]).firstOrNull()!!
                    println("pod: $pod")
                    grid[i + 1][j] = pod
                    val uhlopricka =
                        manual[pod]?.intersect(manual[grid[i][j + 1]].orEmpty())?.minus(grid[i][j])?.firstOrNull()
                    println("uhlopricka: $uhlopricka")
                    grid[i + 1][j + 1] = uhlopricka!!
                } else {
                    val uhlopricka =
                        manual[grid[i + 1][j]]?.intersect(manual[grid[i][j + 1]].orEmpty())?.minus(grid[i][j])
                            ?.firstOrNull()
                    println("uhlopricka: $uhlopricka")
                    grid[i + 1][j + 1] = uhlopricka!!
                }
            }
        }
        return grid[position][position]
    }
}

