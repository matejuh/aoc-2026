fun main() {
    val input = readInput("Day09")
    val mainboard: MutableList<MutableList<Char>> = MutableList(input.size) { MutableList(input[0].length) { '.' } }
    input.forEachIndexed { i, row ->
        row.toCharArray().forEachIndexed { j, tile ->
            mainboard[i][j] = tile
        }
    }
    println(mainboard)
    println(Day09.part1(mainboard))
//    println(Day09.calculateTime(mainboard))
}

object Day09 {
    fun part1(mainboard: MutableList<MutableList<Char>>): Long {
        var found: Boolean

        fun getTile(i: Int, j: Int): Char? =
            mainboard.getOrNull(i)?.getOrNull(j)

        fun getState(i: Int, j: Int, connected: List<Char>): State {
            val tile = getTile(i, j)
            return when (tile) {
                '.' -> State.UNKNOWN
                in connected -> State.CONNECTED
                else -> State.BLOCKED
            }
        }

        fun resolveTile(i: Int, j: Int): Char? {
            val right = getState(i, j + 1, listOf('J', '7', '-'))
            val left = getState(i, j - 1, listOf('L', 'F', '-'))
            val top = getState(i - 1, j, listOf('F', '7', '|'))
            val down = getState(i + 1, j, listOf('L', 'J', '|'))

            println("resolve tile i: $i, j: $j state: right: $right, left: $left, top: $top, down: $down")

            if (right.isConnected() && left.isConnected()) return '-'
            if (right.isConnected() && top.isConnected()) return 'L'
            if (right.isConnected() && down.isConnected()) return 'F'
            if (left.isConnected() && top.isConnected()) return 'J'
            if (left.isConnected() && down.isConnected()) return '7'
            if (top.isConnected() && down.isConnected()) return '|'

            if (right.isBlocked() && left.isBlocked()) return '|'
            if (right.isBlocked() && top.isBlocked()) return '7'
            if (right.isBlocked() && down.isBlocked()) return 'J'
            if (left.isBlocked() && top.isBlocked()) return 'F'
            if (left.isBlocked() && down.isBlocked()) return 'L'
            if (top.isBlocked() && down.isBlocked()) return '-'

            return null
        }

        do {
            found = false
            mainboard.forEachIndexed { i, row ->
                println("row $i: $row")
                row.forEachIndexed { j, tile ->
                    if (tile == '.') {
                        resolveTile(i, j)?.also {
                            mainboard[i][j] = it
                            found = true
                        }
                    }
                }
                println("resolved row $i: $row")
            }
        } while (found)

        mainboard.forEach {
            it.forEach { tile -> print(tile) }
            println()
        }

        return calculateTime(mainboard)
    }

    fun calculateTime(tiles: MutableList<MutableList<Char>>): Long {
        var result = 0L
        tiles.forEachIndexed { i, row ->
            row.forEachIndexed { j, tile ->
                val multiplier = when (tile) {
                    '|' -> 2
                    '-' -> 3
                    'F' -> 5
                    '7' -> 7
                    'L' -> 11
                    'J' -> 13
                    else -> 0
                }
                result += (1 + i + j * 1000) * multiplier
            }
        }
        return result
    }

    private enum class State {
        CONNECTED, BLOCKED, UNKNOWN;

        fun isConnected() =
            this == CONNECTED

        fun isBlocked() =
            this == BLOCKED
    }
}
