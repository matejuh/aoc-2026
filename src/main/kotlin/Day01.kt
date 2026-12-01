fun main() {
    val input = readInput("Day01")
//    println(Day01.part1(input))
    println(Day01.part2(input))
}

object Day01 {
    fun part1(input: List<String>): Int {
        val x = mutableMapOf<Int, Int>()
        return input.map { it.toInt() }
            .associateWithTo(x) { x.getOrDefault(it,0) + 1 }
                .toList()
                .sortedBy { it.second }
            .takeLast(3)
            .fold(1) { acc, (key, _) -> acc * key  }
    }

    fun part2(input: List<String>): Int {
        val x = mutableMapOf<Int, Int>()
        return input.map { it.toInt() }
            .associateWithTo(x) { x.getOrDefault(it,0) + 1 }
            .toList()
            .sortedByDescending { it.second }
            .takeLast(3)
            .fold(1) { acc, (key, _) -> acc * key  }
    }
}
