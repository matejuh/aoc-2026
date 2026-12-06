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
                    val diagonal =
                        manual[grid[i][j + 1]]?.intersect(manual[grid[i + 1][j]].orEmpty())?.minus(grid[i][j])
                            ?.firstOrNull()
                    println("diagonal: $diagonal")
                    grid[i + 1][j + 1] = diagonal!!
                } else if (i == 0) {
                    println(manual.getValue(grid[i][j]))
                    val next = (manual.getValue(grid[i][j]) - grid[i][j - 1] - grid[i + 1][j]).firstOrNull()!!
                    println("next: $next")
                    grid[i][j + 1] = next
                    val diagonal =
                        manual[next]?.intersect(manual[grid[i + 1][j]].orEmpty())?.minus(grid[i][j])?.firstOrNull()
                    println("diagonal: $diagonal")
                    grid[i + 1][j + 1] = diagonal!!
                } else if (j == 0) {
                    println(manual.getValue(grid[i][j]))
                    val under = (manual.getValue(grid[i][j]) - grid[i][j + 1] - grid[i - 1][j]).firstOrNull()!!
                    println("under: $under")
                    grid[i + 1][j] = under
                    val diagonal =
                        manual[under]?.intersect(manual[grid[i][j + 1]].orEmpty())?.minus(grid[i][j])?.firstOrNull()
                    println("diagonal: $diagonal")
                    grid[i + 1][j + 1] = diagonal!!
                } else {
                    val diagonal =
                        manual[grid[i + 1][j]]?.intersect(manual[grid[i][j + 1]].orEmpty())?.minus(grid[i][j])
                            ?.firstOrNull()
                    println("diagonal: $diagonal")
                    grid[i + 1][j + 1] = diagonal!!
                }
            }
        }
        return grid[position][position]
    }

    fun part2(manual: Map<Int, List<Int>>, lookupId: Int, known: Map<Int, Pair<Int, Int>>): Int {
        val size = sqrt(manual.size * 1.0).toInt()
        val startPoints = manual.filter { it.value.size == 2 }

        startPoints.forEach { startPoint ->
            listOf(true, false).forEach { transposition ->
                val grid = MutableList(size) { MutableList(size) { -1 } }
                for (i in 0..<size - 1) {
                    for (j in 0..<size - 1) {
                        if (i == 0 && j == 0) {
                            grid[0][0] = startPoint.key
                            if (transposition) {
                                grid[0][1] = startPoint.value[1]
                                grid[1][0] = startPoint.value[0]
                            } else {
                                grid[0][1] = startPoint.value[0]
                                grid[1][0] = startPoint.value[1]
                            }
                            val diagonal =
                                manual[grid[i][j + 1]]?.intersect(manual[grid[i + 1][j]].orEmpty())?.minus(grid[i][j])
                                    ?.firstOrNull()
                            grid[i + 1][j + 1] = diagonal!!
                        } else if (i == 0) {
                            val next = (manual.getValue(grid[i][j]) - grid[i][j - 1] - grid[i + 1][j]).firstOrNull()!!
                            grid[i][j + 1] = next
                            val diagonal =
                                manual[next]?.intersect(manual[grid[i + 1][j]].orEmpty())?.minus(grid[i][j])
                                    ?.firstOrNull()
                            grid[i + 1][j + 1] = diagonal!!
                        } else if (j == 0) {
                            val under = (manual.getValue(grid[i][j]) - grid[i][j + 1] - grid[i - 1][j]).firstOrNull()!!
                            grid[i + 1][j] = under
                            val diagonal =
                                manual[under]?.intersect(manual[grid[i][j + 1]].orEmpty())?.minus(grid[i][j])
                                    ?.firstOrNull()
                            grid[i + 1][j + 1] = diagonal!!
                        } else {
                            val diagonal =
                                manual[grid[i + 1][j]]?.intersect(manual[grid[i][j + 1]].orEmpty())?.minus(grid[i][j])
                                    ?.firstOrNull()
                            grid[i + 1][j + 1] = diagonal!!
                        }
                    }
                }
                val diffs = known.map { (id, coords) ->
                    var oldCoords: Pair<Int, Int>? = null
                    main@ for (i in grid.indices) {
                        for (j in grid[i].indices) {
                            if (grid[i][j] == id) {
                                oldCoords = i to j
                                break@main
                            }
                        }
                    }
                    coords.first - oldCoords!!.first to coords.second - oldCoords.second
                }
                println("diffs: $diffs")
                if (diffs.distinct().size == 1) {
                    val (x, y) = diffs.first()
                    main@ for (i in grid.indices) {
                        for (j in grid[i].indices) {
                            if (grid[i][j] == lookupId) {
                                println("new coords ${i + x}, ${j + y}")
                                TODO()
                            }
                        }
                    }
                }
            }
        }
        TODO()
    }
}

