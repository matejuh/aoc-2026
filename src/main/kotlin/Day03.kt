import kotlin.math.pow

fun main() {
    val map = readInput("Day03").map { it.toCharArray().toList() }
    println(Day03.part1(map))
}

object Day03 {
    fun part1(map: List<List<Char>>): Int {
        var count = 0
        for (y in map.indices) {
            for (x in map[y].indices) {
                val p1 = map[y][x]
                if (p1 != '#') continue
                for (a in x + 1..<map.size) {
                    val p2 = map[y][a]
                    if (p2 != '#') continue
                    val diff = a - x
                    if (y + diff >= map.size) continue
                    val p3 = map[y + diff][x]
                    if (p3 != '#') continue
                    val p4 = map[y + diff][a]
                    if (p4 != '#') continue
                    else {
                        count++
                    }
                }
            }
        }
        return count
    }
}

private fun Int.pow(pow: Int) = this.toDouble().pow(pow)