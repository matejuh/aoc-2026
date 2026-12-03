fun main() {

//    println(Day02.part1("roygbv".toCharArray())) //11
//    println(Day02.part1("vbgyor".toCharArray())) //30
//    println(Day02.part1("vvvvvv".toCharArray())) //35
    val program = readInput("Day02").first().toCharArray()
//    println(Day02.part2("vrvbvg".toCharArray())) //33
//    println(Day02.part2("groovyyoyo".toCharArray())) //55
//    println(Day02.part2("roygbvroygbvroygbv".toCharArray())) //103
    println(Day02.part2(program))
}

object Day02 {
    fun part1(program: CharArray): Int {
        val colors = "roygbv".toCharArray()
        var distance = 0
        var path = 0
        var steps = 0
        for (color in program) {
            do {
                path = (path + 1) % colors.size
                steps += 1
            } while (colors[path] != color)
            distance += steps
            steps = 0
        }
        return distance
    }

    fun part2(program: CharArray): Int {
        val colors = "roygbv".toCharArray()
        val order = "rvbgyo".toCharArray()
        val sorted = program.sortedBy { order.indexOf(it) }
        var distance = 0
        var path = 0
        var steps = 0
        for (color in sorted) {
            do {
                path = (path + 1) % colors.size
                steps += 1
            } while (colors[path] != color)
            distance += steps
            steps = 0
        }
        return distance
    }
}