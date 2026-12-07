fun main() {
    val instructions = readInput("Day07")
    println(Day07.part1(instructions))
}

object Day07 {
    private const val BETWEEN = "between"
    private const val AT = "at"
    private const val FROM = " from "
    private const val SHOVEL = "SHOVEL"


    fun part1(instructions: List<String>): Position {
        val parsedInstructions = instructions.map { instr ->
            val (location, description) = instr.split(" is ")
            location to when {
                description.startsWith(BETWEEN) -> {
                    val (locationA, locationB) = description.drop(BETWEEN.length+1).split(" and ")
                    Between(locationA, locationB)
                }
                description.startsWith(AT) -> {
                    val (x, y) = description.drop(AT.length + 1).split(",").map { it.toInt() }
                    Position(x, y)
                }
                description.contains(FROM) -> {
                    val (diff, location) = description.split(FROM)
                    val (dx, dy) = diff.split(",").map { it.toInt() }
                    if (location == "H") {
                        println(instr)
                    }
                    Move(location, dx, dy)
                }
                else -> error("Unexpected description: $description")
            }
        }.toMap()

        fun findPosition(id: String): Position {
            val instr = parsedInstructions.getValue(id)
            return when (instr) {
                is Between -> {
                    val positionA = findPosition(instr.locationA)
                    val positionB = findPosition(instr.locationB)
                    val dx = (positionB.x - positionA.x) / 2
                    val dy = (positionB.y - positionA.y) / 2
                    Position(positionA.x + dx, positionA.y + dy)
                }

                is Move -> {
                    val position = findPosition(instr.location)
                    Position(position.x + instr.dx, position.y + instr.dy)
                }

                is Position -> instr
            }
        }
        return findPosition(SHOVEL)
    }
}

sealed interface Instruction

data class Between(val locationA: String, val locationB: String) : Instruction
data class Position(val x: Int, val y: Int) : Instruction
data class Move(val location: String, val dx: Int, val dy: Int) : Instruction