import Day10.Vertex

fun main() {
    val input = readInput("Day12")
    Day12.parse(input)
//    println(Day01.part1(input))
}

object Day12 {

    private val regexp = Regex("Room \"(?<roomNumber>\\w)\"")

    fun parse(input: List<String>) {
        var i = 0

        fun parseRoom(): RoomMap {
            val schema = mutableListOf<CharArray>()
            var line: String = input[i]
            do {
                schema.add(line.toCharArray())
                i += 1
                line = input.getOrNull(i).orEmpty()
            } while (line.isNotEmpty() && i < input.size)
            i += 1
            return RoomMap(schema)
        }

        val rooms = mutableMapOf<Char, Room>()

        do {
            val matchResult = regexp.find(input[i]) ?: error("Unexpected input: ${input[i]}")
            val roomNumber =
                (matchResult.groups["roomNumber"] ?: error("Missing room number: ${input[i]}")).value.toCharArray()
                    .first()
            i += 2
            val recursive = parseRoom()
            val mundane = parseRoom()
            rooms[roomNumber] = Room(recursive, mundane)
            i += 1
        } while (i < input.size - 2)

//        rooms.forEach { (ch, room) ->
//            println("Room $ch:")
//            room.print()
//            println()
//        }

//        rooms.getValue('T').print()
        val expanded = rooms.getValue('T').expandMundane(rooms)
        expanded.print()
        expanded.findPath()
    }


    fun part1(input: List<String>): Int {
        TODO()
    }
}

data class Room(val recursive: RoomMap, val mundane: RoomMap) {
    fun print() {
        recursive.print()
        mundane.print()
    }

    fun expandMundane(rooms: Map<Char, Room>): RoomMap =
        this.recursive.schema.map { row ->
            row.map { roomId -> rooms.getValue(roomId).mundane }
        }.map { row ->
            row.reduce { acc, map ->
                val d = acc.schema.mapIndexed { index, chars ->
                    chars + map.schema[index]
                }
                RoomMap(d)
            }
        }.reduce { acc, map ->
            RoomMap(acc.schema + map.schema)
        }
}

data class RoomMap(val schema: List<CharArray>) {
    fun print() {
        schema.forEach { row ->
            row.forEach {
                print(it)
            }
            println()
        }
    }

    private fun nextMoves(vertex: Vertex): List<Vertex> =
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
                val tileValue = schema.getOrNull(a)?.getOrNull(b)
                when (tileValue) {
                    '.' -> true
                    else -> false
                }
            }.map { (x, y) ->
                val path = vertex.path + (vertex.x to vertex.y)
                Vertex(x, y, path)
            }

    private fun findPath(vertex: Vertex): Int? {
        val visited = mutableSetOf<Vertex>()
        val queue = ArrayDeque<Vertex>()
        queue.add(vertex)
        var found: Vertex? = null
        while (queue.isNotEmpty() && found == null) {
            val vertex = queue.removeFirst()
            if (vertex.y == schema.first().size - 1) {
                found = vertex
            } else {
                if (vertex !in visited) {
                    visited.add(vertex)
                    val children = nextMoves(vertex)
                    queue.addAll(children)
                }
            }
        }
        return found?.path?.apply { println(this) }?.size
    }

    fun findPath(): Int {
        val paths = schema.indices.filter {
            schema.getOrNull(it)?.getOrNull(0) == '.'
        }.map { findPath(Vertex(it, 0, emptyList())) }

        println("Paths: $paths")
        TODO()
    }

    private data class Vertex(val x: Int, val y: Int, val path: List<Pair<Int, Int>>)
}
