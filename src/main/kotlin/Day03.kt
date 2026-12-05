fun main() {
    val map = readInput("Day03").map { it.toCharArray().toList() }
//    println(Day03.part1(map))
    println(Day03.part2(map))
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

    fun part2(map: List<List<Char>>): Int {
        val points = map.indices.flatMap { y ->
            map[y].indices.mapNotNull { x ->
                (y to x).takeIf { map[y][x] == '#' }
            }
        }
        val combinations = points.flatMap { (ax, ay) ->
            points.mapNotNull { (by, bx) ->
                if (ay == bx && ax == by) {
                    null
                } else {
                    (ax to ay) to (by to bx)
                }
            }
        }
        return combinations.filter { (a, b) ->
            val (ay, ax) = a
            val (by, bx) = b
            val (ddy, ddx) = (by - ay) to (bx - ax)
            val (cy, cx) = (ay + ddx) to (ax - ddy)
            val (dy, dx) = (by + ddx) to (bx - ddy)
//            println("dd: y: $ddy x: $ddx")
//            println("A: $ay $ax")
//            println("B: $by $bx")
//            println("C: $cy $cx")
//            println("D: $dy $dx")
            map.getOrNull(cy)?.getOrNull(cx) == '#' && map.getOrNull(dy)?.getOrNull(dx) == '#'
        }.size / 4
    }
}

